/*
package com.baoming.sys.controller;

import com.baoming.framework.utils.*;
import com.baoming.sys.domain.QiniuImg;
import com.baoming.sys.service.QiniuImgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

*/
/**
 * @ClassName: WgUeditorContorller
 * @Description: 百度富文本编辑器
 * @author Administrator
 * @date 2017年5月24日 上午7:49:29
 *//*

@RestController
@RequestMapping("ueditor")
public class UeditorContorller {

	@Autowired
    QiniuImgService qiniuImgService;
	*/
/**
	 * ue上传图片
	 * @param upfile
	 * @param request
	 * @param response
	 * @return
	 *//*

	@ResponseBody
	@RequestMapping(value="/ueditorUpload")
	public Map<String, Object> ueditorUpload (@RequestParam("upfile") MultipartFile upfile, HttpServletRequest request, HttpServletResponse response){
		Map<String, Object> params = new HashMap<String, Object>();
		System.out.println("------------ue文件入口----------------------------");
		try{
			 //todo 暂时 需配置
			 String basePath = "G:/usr/upload";
			 String visitUrl = "/ueditor/show";
			 if(basePath == null || "".equals(basePath)){
				 basePath = "/usr/local/nginx/html/upload";  //与properties文件中uploading.url相同，未读取到文件数据时为basePath赋默认值
			 }
			 if(visitUrl == null || "".equals(visitUrl)){
				 visitUrl = "/upload/"; //与properties文件中visit.url相同，未读取到文件数据时为visitUrl赋默认值
			 }
			 String ext = StringUtils.getExt(upfile.getOriginalFilename());
			 String fileName = String.valueOf(System.currentTimeMillis()).concat("_").concat(RandomUtils.getRandom(6)).concat(".").concat(ext);
			 StringBuilder sb = new StringBuilder();
			 //拼接保存路径
			 sb.append(basePath).append("/").append(fileName);
//			 visitUrl = visitUrl.concat(fileName);
			 visitUrl = visitUrl + "?file_url="+URLEncoder.encode(fileName);
			 File f = new File(sb.toString());
			 if(!f.exists()){
				 f.getParentFile().mkdirs();
			 }
			 OutputStream out = new FileOutputStream(f);
			 
			 System.err.print("-----------文件上传路径：-----"+ sb);
			 
			 FileCopyUtils.copy(upfile.getInputStream(), out);
			 params.put("state", "SUCCESS");
			 params.put("url", visitUrl);
			 params.put("size", upfile.getSize());
			 params.put("original", fileName);
			 params.put("type", upfile.getContentType());
		} catch (Exception e){
			 params.put("state", "ERROR");
		}
		 return params;
	}

	*/
/**
	 * ue上传图片到七牛
	 * @return
	 *//*

	@ResponseBody
	@RequestMapping(value="/uploadForQn")
	public Map<String, Object> ueditorUploadForQn (MultipartFile upfile, HttpServletRequest request, HttpServletResponse response) throws IOException {
		Map<String, Object> params = new HashMap<String, Object>();
		System.out.println("------------ue文件入口----------------------------");

		String fileName= DateUtils.format(new Date(), "yyyyMMdd") + "/"+ UUID.randomUUID().toString().replaceAll("-","")+upfile.getOriginalFilename().substring(upfile.getOriginalFilename().lastIndexOf("."));
		//上传文件
		String url=new QiNiuUpload().upload(upfile.getBytes(), fileName);
		System.out.println("-----url-------"+url);

		//保存文件信息
		QiniuImg qiniuImg= new QiniuImg();
		qiniuImg.setUrl(url);
		qiniuImg.setQiniuImgId(UuidUtils.uuid());
		qiniuImg.setCreateTime(new Date());
		qiniuImgService.saveImg(qiniuImg);


		params.put("state", "SUCCESS");
		params.put("url", url);
		params.put("size", upfile.getSize());
		params.put("original", fileName);
		params.put("type", upfile.getContentType());
		return params;
	}

	@RequestMapping(value="/show")
	public void showImg(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String fileDir = request.getParameter("file_url");
		//todo 暂时 需配置
		fileDir = "G:/usr/upload/"+ fileDir;
		InputStream inStream = null;
		OutputStream outputStream = null;
		try {
			File file = new File(fileDir);
			// 取得文件名。
			String fileName = file.getName();
			if (request.getHeader("User-Agent").toLowerCase().indexOf("firefox") > 0) {
				fileName = new String(fileName.getBytes("UTF-8"), "ISO8859-1");//firefox浏览器
			} else {
				fileName = URLEncoder.encode(fileName, "UTF-8");//IE浏览器
			}
//			response.setContentType("APPLICATION/OCTET-STREAM;charset=UTF-8");
			response.setContentType("image/png;charset=UTF-8");
			response.addIntHeader("Content-Length", (int)file.length());
//			response.addHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
			response.addHeader("Content-Disposition", "inline; filename=\"" + fileName + "\"");
			response.setCharacterEncoding("utf-8");
			// 以流的形式下载文件。
			inStream = new FileInputStream(file);
                */
/*创建输出流*//*

			byte[] buf = new byte[4096];
			outputStream = response.getOutputStream();
			int readLength;
			while (((readLength = inStream.read(buf)) != -1)) {
				outputStream.write(buf, 0, readLength);
			}
			inStream.close();
		} catch (IOException ex) {
			ex.printStackTrace();
			throw new RuntimeException("文件读取错误，可能此文件已被移除！");
		} finally {
			if (inStream != null) {
				inStream.close();
			}
			if (outputStream != null) {
				outputStream.flush();
				outputStream.close();
			}
		}
		return;

	}
	
	
}
*/
