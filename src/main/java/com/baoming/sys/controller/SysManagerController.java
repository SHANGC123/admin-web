package com.baoming.sys.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.baoming.framework.utils.PageUtils;
import com.baoming.framework.utils.Query;
import com.baoming.framework.web.R;
import com.baoming.sys.domain.Manager;
import com.baoming.sys.domain.Role;
import com.baoming.sys.service.DictItemService;
import com.baoming.sys.service.ManagerService;
import com.baoming.sys.service.RoleService;

@Controller
@RequestMapping(value="/manager")
public class SysManagerController{
	
	@Autowired
	private ManagerService managerService;
	@Autowired
	private RoleService roleService;
	@Autowired
	private DictItemService dictItemService;

	
	
	@RequestMapping(value="/managerIndex")
	public String managerIndex(){
		return "manager/managerIndex";
	}
	
	@RequestMapping(value="/queryManagerList")
	@ResponseBody
	public PageUtils listAll(@RequestParam Map<String,Object> params){
		Query query = new Query(params);
		//获取所有记录总数
		int totalCount = managerService.queryManagerListByParam(params).size();
		//查询分页记录
		List<Manager> list = managerService.queryManagerListByParam(query);
		
		PageUtils pageUtil = new PageUtils(list, totalCount, query.getLimit(), query.getPage());
		
		return pageUtil;
	}
	
	@RequestMapping(value="/addManager")
	public String addManager(){
		return "manager/addManager";
	}
	
	/**
	 * 查询角色列表
	 * @return
	 */
	@RequestMapping(value = "/queryRoleList")
	@ResponseBody
	public R queryRoleList(){
		List<Role> roleList = roleService.queryRoleList();
		return R.ok().put("list", roleList);
	}

	/**
	 * 查询用户列表
	 * @return
	 */
	@RequestMapping(value = "/selectManagerList")
	@ResponseBody
	public R selectManagerList(){
		List<Manager> managerList = managerService.selectManagerList();
		return R.ok().put("list", managerList);
	}

	/**
	 * 保存更新人员
	 * @return
	 */
	@RequestMapping(value = "/saveManager")
	@ResponseBody
	public R saveManager(Manager manager){
		
		if(manager.getManagerId() == null || "".equals(manager.getManagerId())){
			//检查手机是否存在
			Manager managerInfo = managerService.selectManagerByPhone(manager.getPhone());
			if(managerInfo != null){
				return R.error("登录手机已存在,请重新输入！");
			}else{
				boolean bl = managerService.insertManager(manager);
				if(bl == true){
					return R.ok("保存成功！");
				}else{
					return R.error("保存失败!");
				}
			}
		}else{
			Map<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("managerId", manager.getManagerId());
			paramMap.put("phone", manager.getPhone());
			
			//检查
			boolean bl = managerService.checkPhone(paramMap);
			if(bl == true){
				return R.error("登录手机已存在,请重新输入！");
			}else{
				//修改
				bl = managerService.upateManager(manager);
				if(bl == true){
					return R.ok("更新成功！");
				}else{
					return R.error("更新失败！");
				}
			}
			
		}
		
	}
	/**
	 * 展示人员详情
	 * @param managerId
	 * @param model
	 * @return
	 */
	@RequestMapping(value = "/getManagerInfo")
	public String getManagerInfo(String managerId,Model model){
		Manager manager = managerService.selectManagerById(managerId);
		model.addAttribute("sysManager", manager);
		return "manager/addManager";
	}
	/**
	 * 删除
	 * @param managerId
	 * @return
	 */
	@RequestMapping(value = "/delManager")
	@ResponseBody
	public R delManager(String managerId){
		boolean bl = managerService.deleteByPrimaryKey(managerId);
		if(bl == true){
			return R.ok("删除成功！");
		}else{
			return R.error("删除失败！");
		}
	}
}
