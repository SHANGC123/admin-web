package com.baoming.sys.service;

import com.baoming.framework.utils.MD5Tools;
import com.baoming.framework.utils.StringUtils;
import com.baoming.framework.utils.UuidUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import com.baoming.sys.domain.DictItem;
import com.baoming.sys.domain.Manager;
import com.baoming.sys.mapper.DictItemMapper;
import com.baoming.sys.mapper.ManagerMapper;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * Created by tdk on 17/9/18.
 */
public class ManagerService {

    @Autowired
    ManagerMapper managerMapper;
    @Autowired
    DictItemMapper dictItemMapper;
    @Autowired
    StringRedisTemplate redisTemplate;

    /**
     * 根据phone查询manager信息
     * @param phone
     * @return
     */
    public Manager selectManagerByPhone(String phone){
        return managerMapper.selectManagerByPhone(phone);
    }

    /**
     * 获取管理员权限集合
     * @param managerId
     * @return
     */
    public List<String> queryMenuListStrbyManagerId(String managerId){
        return managerMapper.selectMenuListByManagerId(managerId);
    }

    public Manager selectManagerById(String managerId) {
        return managerMapper.selectByPrimaryKey(managerId);
    }

    /**
     * 更新密码
     * @param manager
     */
    public boolean upatePassword(Manager manager) {
        return managerMapper.updateByPrimaryKey(manager)>0 ?true:false;
    }

    public List<Manager> queryManagerListByParam(Map<String,Object> paramMap){
    	return managerMapper.queryManagerListByParam(paramMap);
    }
    
    
    public boolean upateManager(Manager manager) {
        if (StringUtils.isNotEmpty(manager.getbaomingWorkId())){
            DictItem dictItem = dictItemMapper.selectByPrimaryKey(manager.getbaomingWorkId());
            manager.setbaomingWorkName(dictItem.getName());
        }
    	return managerMapper.updateByPrimaryKeySelective(manager)>0 ?true:false;
    }
    
    public boolean insertManager(Manager manager){
    	//保存创建人
    	Subject subject = SecurityUtils.getSubject();
		Manager loginManager = (Manager)subject.getSession().getAttribute("manager");
		manager.setCreateManagerId(loginManager.getManagerId());
		if (StringUtils.isNotEmpty(manager.getbaomingWorkId())){
            DictItem dictItem = dictItemMapper.selectByPrimaryKey(manager.getbaomingWorkId());
            manager.setbaomingWorkName(dictItem.getName());
        }
    	manager.setManagerId(UuidUtils.uuid());
    	manager.setCreateTime(new Date());
    	manager.setPassword(MD5Tools.MD5(manager.getPassword()));
    	return managerMapper.insertSelective(manager) > 0 ? true:false;
    }
    
    public boolean checkPhone(Map<String,Object> paramMap){
    	return managerMapper.checkPhone(paramMap) > 0 ?true:false;
    }
    
    public boolean deleteByPrimaryKey(String managerId){
    	return managerMapper.deleteByPrimaryKey(managerId) > 0?true:false;
    }

    public List<Manager> selectManagerList(){
        return managerMapper.selectManagerList();
    }
}
