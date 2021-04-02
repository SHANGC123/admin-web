/*
package com.baoming.sys.controller;

import java.util.*;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.baoming.framework.web.R;
import com.baoming.sys.domain.Manager;

*/
/**
 * 首页数据
 * Created by moloch on 2017/9/23.
 *//*

@Controller
@RequestMapping("/sysMain")
public class SysMainController {

	@Autowired
	private NoticeService noticeService;
	@Autowired
	private PopularPostService popularPostService;
	
	
    //跳转首页
    @RequestMapping("/goMainIndex")
    @RequiresPermissions("login:success")
    public String goMainIndex(Map<String,Object> map,Model model){
        Subject subject = SecurityUtils.getSubject();
        Manager manager = (Manager) subject.getSession().getAttribute("manager");
        model.addAttribute("loginTime",new Date());
        model.addAttribute("manager",manager);
        return "mainIndex";
    }

    //主页面导航条用户信息
    @RequestMapping("/getUserInfo")
    @ResponseBody
    public R getUserInfo(){
        String userName=null;
        String managerId=null;
        String phone = null;
        Subject subject = SecurityUtils.getSubject();
        Manager manager = (Manager) subject.getSession().getAttribute("manager");
        if(manager!=null){
            userName=manager.getNickName();
            managerId = manager.getManagerId();
            phone = manager.getPhone();
        }
        return R.ok().put("managerName", userName).put("managerId", managerId).put("phone", phone).put("indexMenu","m14");
    }
    
   //首页消息
    @SuppressWarnings("unchecked")
	@RequestMapping("/goMes")
    @RequiresPermissions("login:success")
    @ResponseBody
    public List mess(Map<String,Object> map,Model model){
      Map<String,Object> m = new HashMap<String,Object>();
      Subject subject = SecurityUtils.getSubject();
      Manager manager = (Manager) subject.getSession().getAttribute("manager");
      HomePageMes  mn = new HomePageMes();
      List<Object> list = new ArrayList<Object>();
      if(manager!=null){
    	  map.put("managerId", manager.getManagerId());
    	  m.put("managerId", manager.getManagerId());
      }
      	List<NoticeSuff> noticeList = noticeService.selectAll(map);
      	List<PopularPost> postList = popularPostService.selectMes();
    	for (NoticeSuff n : noticeList) {
    		HomePageMes  h = new HomePageMes();
    		h.setId("'m9','m19','m20'");
    		h.setTime(n.getCreateTime());
    		h.setType("新的小区公告");
    		list.add(h);
		}
    	for (PopularPost c : postList) {
    		HomePageMes h = new HomePageMes();
    		h.setId("'m11','m61','m59'");
    		h.setTime(c.getCreateTime());
    		h.setType("新的首页热帖");
    		list.add(h);
		}

    	ListSortUtil sort = new ListSortUtil();
    	Collections.sort(list,sort);
    	if(list.size()<=20) {
    		return list;
    	}else {
    		return list.subList(0, 20);
    	}
    }
    
    

}
*/
