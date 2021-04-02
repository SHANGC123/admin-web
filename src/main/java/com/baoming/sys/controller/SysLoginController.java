package com.baoming.sys.controller;

import com.baoming.framework.utils.MD5Tools;
import com.baoming.framework.utils.RandomUtils;
import com.baoming.framework.web.AbstractController;
import com.baoming.framework.web.R;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.baoming.sys.domain.Manager;
import com.baoming.sys.service.ManagerService;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;


/**
 * 登录
 * author：moloch
 */
@Controller
@RequestMapping(value="/login")
public class SysLoginController extends AbstractController {

    @Autowired
    ManagerService managerService;

    @RequestMapping(value="/index")
    public  String index(Model model){
        return "login";
    }

    /**
     * 密码登陆
     * @param userName
     * @param password
     * @param request
     * @return
     */
    @RequestMapping(value="/userName")
    @ResponseBody
    public R loginSystem(String userName, String password, String imageCode, HttpServletRequest request){

        //2:判断验证码是否正确  不区分大小写
            Subject subject = SecurityUtils.getSubject();
            UsernamePasswordToken token = new UsernamePasswordToken(userName, MD5Tools.MD5(password) );
            try{
                subject.login(token);
                Manager manager = managerService.selectManagerByPhone(userName);
                subject.getSession().setAttribute("manager", manager);//当前登录对象
                request.getSession().setAttribute("userPhone", manager.getPhone());//当前登录手机号码
                request.getSession().setAttribute("managerId", manager.getManagerId());//当前登录Id
                return R.ok("恭喜你，成功登陆").put("forwardUrl", request.getServletContext().getContextPath()+"/login/main");
            }catch(Exception e){
                e.printStackTrace();
                return R.error(1,e.getMessage()).put("forwardUrl", "index.jsp");
            }

//        }else{
//            return  R.error(1, "验证码验证失败").put("forwardUrl","/index.jsp");
//        }
    }

    /**
     * 登陆成功
     * @return
     */
    @RequestMapping(value="/main")
    @RequiresPermissions("login:success")
    public  String loginMain(){
        return "blank";
    }

    /**
     * 短信登陆
     * @param phone
     * @param smsCode
     * @param request
     * @return
     */
    /*@RequestMapping(value="/smsLogin")
    @ResponseBody
    public  R loginSms(String phone,String smsCode,HttpServletRequest request){
        Object attr = "";//valueOperations.get(String.format("USER:SMS:CODE:S:[%s]",phone));
        if(null == attr){
            return  R.error(1, "验证码验证失败").put("forwardUrl","/index.jsp");
        }
        String code = attr.toString();
        //2:判断验证码是否正确  不区分大小写
        if(!StringUtils.isEmpty(smsCode) && smsCode.toUpperCase().equals(code)){
            Manager manager = managerService.selectManagerByPhone(phone);
            if(manager!=null){
                Subject subject = SecurityUtils.getSubject();
                UsernamePasswordToken token = new UsernamePasswordToken(manager.getPhone(), manager.getPassword());
                subject.login(token);
                subject.getSession().setAttribute("manager", manager);//当前登录对象
                request.getSession().setAttribute("userPhone", manager.getPhone());//当前登录手机号码
                request.getSession().setAttribute("managerId", manager.getManagerId());//当前登录Id
                return R.ok("恭喜你，成功登陆").put("forwardUrl", request.getServletContext().getContextPath()+"/login/main");
            }else{
                return R.error(1, "账号不存在").put("forwardUrl", "/index.jsp");
            }
        }else{
            return  R.error(1, "验证码验证失败").put("forwardUrl","/index.jsp");
        }
    }*/

    @RequestMapping(value="/logout")
    public  String logout(){
        SecurityUtils.getSubject().logout();
        return "redirect:/login/index";
    }


    @RequestMapping(value="/sendSms")
    @RequiresPermissions("login:sendSms")
    @ResponseBody
    public  R sendSms(@RequestParam String phone,HttpServletRequest request) throws Exception{
        Manager user = managerService.selectManagerByPhone(phone);
        if(user!=null){
            //需要增加短信限制短信下发频率功能
            int  randNum= RandomUtils.getRandNum(1, 999999);
            request.getSession().setAttribute(request.getSession().getId()+phone, randNum);
            //valueOperations.set(String.format("USER:SMS:CODE:S:[%s]",phone),String.valueOf(randNum),15*60, TimeUnit.SECONDS);
            String	smsCode= String.valueOf(randNum);
            logger.info("短信随机码为：{}",smsCode);

            Map<String, Object> params = new HashMap<String, Object>();
            params.put("phone", phone);
            params.put("randomCode", smsCode);
            params.put("mark", "25");

            return R.ok().put("status",1);
        }else{
            return R.error(1, "账号不存在").put("msg", "您输入的手机号不存在，请重新输入");
        }
    }


    @RequestMapping(value="/queryUserInfo")
    @RequiresPermissions("user:login:userInfo")
    public  String queryUserInfo(String phone,HttpServletRequest request){
        return "common/left";
    }

    @RequestMapping(value="/forgetpasswd")
    public  String forgetpasswd(String phone,HttpServletRequest request){
        return "wg/wgEmployee/forgetpasswd";
    }

    @RequestMapping(value="/smscodeCheck")
    public R checkSmscode(@RequestParam String phone,@RequestParam String smsCode,HttpServletRequest request){
        if(phone == null || phone.equals("")){
            return R.error(1, "请输入手机号");
        }
        if(smsCode == null || smsCode.equals("")){
            return R.error(1, "请输入验证码");
        }
        String code = request.getSession().getAttribute(request.getSession().getId()+phone).toString();
        Manager manager = managerService.selectManagerByPhone(phone);
        if(manager!=null){
            //2:判断验证码是否正确  不区分大小写
            if(!StringUtils.isEmpty(smsCode) && smsCode.toUpperCase().equals(code)){
                return R.ok();
            }else{
                return  R.error(1, "验证码验证失败");
            }
        }else{
            return R.error(1, "账号不存在");
        }
    }

    @RequestMapping(value="/forgetpasswdSave")
    public String forgetpasswdSave(@RequestParam Map<String, String> params,HttpServletRequest request){
        //根据手机号获取当前
        Manager manager= managerService.selectManagerByPhone(String.valueOf(params.get("phone")));
        manager.setPassword(MD5Tools.MD5(String.valueOf(params.get("newPasswd"))));
        managerService.upatePassword(manager);
        return "redirect:/login/index";
    }

}
