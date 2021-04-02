package com.baoming.framework.config.shrio;

import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import com.baoming.sys.domain.Manager;
import com.baoming.sys.service.ManagerService;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/*
 * 使用apache  shrio对访问权限进行控制
 * 			   采用           数据注解的形式URL进行验证
 * 					 页面通过标签的形式对按钮进行控制
 * Created by tdk on 17/9/18.
*/


public class MyShiroRealm extends AuthorizingRealm {

    @Resource
    ManagerService managerService;

    //鉴定账号是否正确
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException {
        String userName = (String)authenticationToken.getPrincipal();
        //查询数据库
        Manager manager = managerService.selectManagerByPhone(userName);
        String password = new String((char[]) authenticationToken.getCredentials());
        if(manager==null){
            throw new UnknownAccountException("对不起、账号不存在！");//没找到帐号
        }
        else if(! manager.getPassword().equals(password)){
            throw new IncorrectCredentialsException("输入密码有误，请重新输入");
        }
        //账号锁定
        /*if(user.getStatus() == 0){
            throw new LockedAccountException("账号已被锁定,请联系管理员");
        }*/
        //成功了 进行访问
        SimpleAuthenticationInfo info = new SimpleAuthenticationInfo(manager, password, getName());
        return info;

    }

    // 为当前登陆成功的用户授予权限和角色，已经登陆成功了
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        Manager manager =   (Manager) principals.getPrimaryPrincipal(); //获取用户信息
        SimpleAuthorizationInfo authorizationInfo = new SimpleAuthorizationInfo();
        //用户权限列表
        List<String> listStr= managerService.queryMenuListStrbyManagerId(manager.getManagerId());
        Set<String> permsSet = new HashSet<String>();
        for(String perms : listStr){
            if(StringUtils.isBlank(perms)){
                continue;
            }
            permsSet.addAll(Arrays.asList(perms.trim().split(",")));
        }
        // 被访问的请求地址 靠set中的值鉴定
        //	authorizationInfo.setRoles(roles);
        authorizationInfo.setStringPermissions(permsSet);
        return authorizationInfo;
    }

    //清除缓存
    public void clearCached() {
        PrincipalCollection principals = SecurityUtils.getSubject().getPrincipals();
        super.clearCache(principals);
    }
}
