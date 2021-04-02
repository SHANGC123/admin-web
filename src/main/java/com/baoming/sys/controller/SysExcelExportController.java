package com.baoming.sys.controller;

import com.baoming.framework.utils.*;
import com.google.common.collect.Lists;
import com.baoming.framework.excel.ExportExcel;
import com.baoming.framework.jdbc.DynamicQuery;
import com.baoming.framework.jdbc.Parameter;
import com.baoming.framework.jdbc.SimpleJdbcTemplate;
import com.baoming.framework.jdbc.StringUtil;
import com.baoming.framework.web.R;
import org.apache.poi.ss.usermodel.Row;
import org.apache.shiro.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.baoming.sys.domain.ExcelLog;
import com.baoming.sys.domain.Menu;
import com.baoming.sys.service.ExcelExportService;
import com.baoming.sys.service.MenuService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;

@Controller
@RequestMapping(value="/sysExcelExport")
public class SysExcelExportController {

	@Autowired
	ExcelExportService excelExportService;
	@Resource
	SimpleJdbcTemplate simpleJdbcTemplate;
	@Autowired
	MenuService menuService;

	/**
	 * 跳转Excel列表页
	 * @return
	 */
	@RequestMapping("/goExcelIndex")
	public String goExcelIndex(){
		return "sys/excel/excelIndex";
	}



	/**
	 * 查询列表
	 * @param params
	 * @return
	 */
	@RequestMapping("/queryExcelLogPage")
	@ResponseBody
	public PageUtils queryExcelLogPage(@RequestParam Map<String,Object> params){
		Query query=new Query(params);
		int count =excelExportService.queryExcelList(params).size();
		List<ExcelLog> list = excelExportService.queryExcelList(query);
		PageUtils pageUtil = new PageUtils(list, count, query.getLimit(), query.getPage());
		return  pageUtil;
	}


	@RequestMapping("/goExcelSave")
	public String goExcelSave(){
		return "sys/excel/excelSave";
	}

	/**
	 * 新增
	 * @param excelLog
	 * @return
	 */
	@RequestMapping("/saveExcelLog")
	@ResponseBody
	public R saveExcelLog(ExcelLog excelLog){
		excelLog.setExcelLogId(UuidUtils.uuid());
		return R.ok().put("result", excelExportService.save(excelLog));
	}


	@RequestMapping("/selectById")
	public String selectById(String excelLogId,Model model){
		ExcelLog excelLog = excelExportService.selectByPrimaryKey(excelLogId);
		model.addAttribute("excelLog", excelLog);
		return "sys/excel/excelUpdate";
	}


	@RequestMapping("/updateExcelLog")
	@ResponseBody
	public R updateExcelLog(ExcelLog excelLog){
		return R.ok().put("result", excelExportService.updateByPrimaryKey(excelLog));
	}

	@RequestMapping("/deleteById")
	@ResponseBody
	public R deleteById(String excelLogId){
		return R.ok().put("result", excelExportService.deleteByPrimaryKey(excelLogId));
	}

	/**
	 *获取导出参数
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("/getExcelParams")
	@ResponseBody
	public R ExcelExport(HttpServletRequest request,HttpServletResponse response) throws Exception{

		Map<String,String> parameters = New.lMap();
		StringBuilder excelParams = new StringBuilder();
		Map<String,String[]>  map = request.getParameterMap();
		if(null!=map && map.size()>0){
			String key,value;
			for(Map.Entry<String,String[]> entry : map.entrySet()){
				key = entry.getKey();
				value = StringUtils.join(entry.getValue(), ",");

				if(StringUtils.isNullOrEmpty(value)){
					parameters.put(key,null);
				}else{
					parameters.put(key, value.trim());
				}

			}
		}

		//构造excel参数
		if(null!=parameters && parameters.size()>0){
			String key,value;
			for(Map.Entry<String,String> entry : parameters.entrySet()){
				key = entry.getKey();
				value = entry.getValue();

				if("queryExcelId".equals(key) || "startTime".equals(key) || "endTime".equals(key)){
					continue;
				}
				//过滤查询条件
				if(StringUtils.isNotEmpty(parameters.get("searchParams")) && "search".equals(key)){
					continue;
				}

//				//过滤有操作符的参数；
//				boolean isOp = false;
//				if(StringUtils.isNotEmpty(parameters.get("operation"))){
//					String operation = parameters.get("operation");
//					String[] sp = operation.split(",");
//					for(String p:sp){
//						String[] osp = p.split(":");
//						if(osp[0].equals(key)){
//							isOp = true;
//						}
//					}
//				}
//				if(isOp)continue;

				if(StringUtils.isNotEmpty(value)){
					//search 配置
					if("searchParams".equals(key)){
						String[] sp = value.split(",");
						for(String p :sp){
							if(StringUtils.isNotEmpty(parameters.get("search"))){
								excelParams.append(p + "::like::%" + parameters.get("search") +"%;");
							}
						}
					}else if("operation".equals(key)){

						if(StringUtils.isNotEmpty(parameters.get("startTime"))){
							excelParams.append(value + "::>=::" + parameters.get("startTime") +";");
						}

						if(StringUtils.isNotEmpty(parameters.get("endTime"))){
							excelParams.append(value + "::<=::" + parameters.get("endTime") + ";");
						}

//						String[] sp = value.split(",");
//						for(String p:sp){
//							String[] osp = p.split(":");
//							if(StringUtils.isNotEmpty(parameters.get(osp[0]))){
//								excelParams.append(osp[0] + ":" +osp[1] +":" +parameters.get(osp[0]) +";");
//							}
//						}
					}else{
						excelParams.append(key + "::=::" + value.trim() +";");
					}
				}

			}

		}

		return R.ok().put("queryExcelId",parameters.get("queryExcelId")).put("excelParams", URLEncoder.encode(excelParams.toString()));
	}



	/**
	 * 导出Excel
	 *
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("/ExcelExport")
	public R ExcelExport(@RequestParam(value = "queryExcelId",required = true)String queryExcelId,@RequestParam(value = "excelParams",required = false)String excelParams,HttpServletRequest request,HttpServletResponse response) throws Exception{
		OutputStream os = null;

		ExcelLog excellog = excelExportService.selectByPrimaryKey(queryExcelId);
		String title = excellog.getExcelHeader();
		String sql = excellog.getExcelSql();
		Menu menu = menuService.queryByPrimaryKey(excellog.getExcelMenu());
		String tname = menu.getName();
		excelParams = StringUtils.isNullOrEmpty(excelParams) ? excellog.getExcelParameters():excelParams;
		String[] title2 = title.split(",");
		Map<String,String> map1=new LinkedHashMap<>();
		for (int i = 0; i < title2.length; i++) {
			map1.put(title2[i].substring(0, title2[i].lastIndexOf("=")),title2[i].substring(title2[i].indexOf("=")+1));
		}
		String[] rowHearder = new String[map1.keySet().size()];
		List<String> headerList = Lists.newArrayList();
		Iterator<String> hearderSet = map1.keySet().iterator();
		int temp=0;
		rowHearder[temp]=null;
		String hearderKey=null;
		while (hearderSet.hasNext()) {
			 hearderKey=hearderSet.next();
			rowHearder[temp]=hearderKey;
			headerList.add(map1.get(hearderKey));//添加对应的值
			temp++;
		}

		//处理参数
		DynamicQuery query = new DynamicQuery();
		if (StringUtils.isNotEmpty(excelParams)) {
			List<Parameter> ps = new ArrayList<Parameter>();

			String[] param2 = excelParams.split(";");
			Parameter parameter = null;
			for (int i = 0; i < param2.length; i++) {
				String[] p3 = param2[i].split("::");
				parameter = new Parameter(StringUtil.camelToUnderline(p3[0]),p3[1],p3[2]);
				if(parameter.getField().equals("order_by")){
					query.setOrderBy(String.valueOf(parameter.getValue()));
					continue;
				}
				if(parameter.getField().equals("group_by")){
					query.setGroupBy(String.valueOf(parameter.getValue()));
					continue;
				}

				ps.add(parameter);
			}
			query.addAllParameter(ps);

		}
		//小区权限参数
		Object[] pas = new Object[1];
		pas[0] = SecurityUtils.getSubject().getSession().getAttribute("managerId");
		query.setPas(pas);

		List<Map<String, Object>> dataList = simpleJdbcTemplate.queryDateTempletForList(sql,query);

		//导出excl表格
		ExportExcel ee = new ExportExcel(tname, headerList);
		for (int i = 0; i < dataList.size(); i++) {
			Row row = ee.addRow();
			for (int k = 0; k < rowHearder.length; k++) {
				ee.addCell(row,k, dataList.get(i).get(rowHearder[k]));
			}
		}
		String fileExtName = "xls";
		String time = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
		String newFileName =tname+time + "." + fileExtName;
		response.setContentType("application/force-download");
		try {
			ee.write(response,newFileName);
		} finally {
			ee.dispose();
		}
		return null;
	}

}