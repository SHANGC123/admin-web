/*
package com.baoming.sys.controller;


import com.baoming.sys.domain.QiniuImg;
import com.baoming.sys.service.QiniuImgService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.baoming.framework.utils.DateUtils;
import com.baoming.framework.utils.QiNiuUpload;
import com.baoming.framework.utils.UuidUtils;
import com.baoming.framework.web.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.UUID;

@Controller
@RequestMapping("UploadController")
public class UploadController {
	
	@Autowired
    QiniuImgService qiniuImgService;

	*/
/**
	 * 七牛云
	 * 上传文件
	 *//*

	@RequestMapping("/upload")
    @ResponseBody
	public R upload(@RequestParam("file") MultipartFile file) throws Exception {
		*/
/*if (file.isEmpty()) {
			return R.error("上传文件不能为空！");
		}*//*

		String fileName= DateUtils.format(new Date(), "yyyyMMdd") + "/"+UUID.randomUUID().toString().replaceAll("-","")+file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
		//上传文件
		String url=new QiNiuUpload().upload(file.getBytes(), fileName);
		System.out.println("-----url-------"+url);
		//保存文件信息
		QiniuImg qiniuImg= new QiniuImg();
		qiniuImg.setUrl(url);
		qiniuImg.setQiniuImgId(UuidUtils.uuid());
		qiniuImg.setCreateTime(new Date());
		qiniuImgService.saveImg(qiniuImg);
		return R.ok().put("url", url);
		*/
/*//*
/解决IE兼容问题
		ObjectMapper mapper = new ObjectMapper();   
		String content = mapper.writeValueAsString(R.ok().put("url", url));    
		*//*

		//return content; 
	}


}
*/
