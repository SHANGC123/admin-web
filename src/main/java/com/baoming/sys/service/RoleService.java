package com.baoming.sys.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.baoming.framework.utils.UuidUtils;
import com.baoming.sys.domain.Role;
import com.baoming.sys.domain.RoleMenu;
import com.baoming.sys.mapper.RoleCommunityMapper;
import com.baoming.sys.mapper.RoleMapper;
import com.baoming.sys.mapper.RoleMenuMapper;

/**
 * Created by tdk on 17/9/18.
 */
@Transactional
public class RoleService {
	
	@Autowired
	RoleMapper roleMapper;
	
	@Autowired
	RoleMenuMapper roleMenuMapper;
    
    @Autowired
	RoleCommunityMapper roleCommunityMapper;
	
	public List<Role> queryRoleList(){
		return roleMapper.queryRoleList();
	}
	
	public List<Role> queryRoleListByParam(Map<String,Object> paramMap){
		return roleMapper.queryRoleListByParam(paramMap);
	}
	

    public boolean updateRoleMenu(String roleId,String name,String remark,String roleMenus){
    	//更新
    	Role role = new Role();
    	role.setName(name);
    	role.setDes(remark);
    	role.setRoleId(roleId);
    	roleMapper.updateByPrimaryKey(role);
    	
    	boolean bl = true;
    	
    	
    	//删除记录
    	int r = roleMenuMapper.deleteByRoleId(roleId);
    	
    	if(r >= 0){
    		if(roleMenus != null && roleMenus != ""){
    			String[] menus = roleMenus.split(",");
        		//批量新增
        		for(int i = 0;i<menus.length;i++){
        			RoleMenu roleMenu = new RoleMenu();
        			roleMenu.setRoleId(roleId);
        			roleMenu.setMenuId(menus[i]);
        			int result = roleMenuMapper.insertSelective(roleMenu);
        			if(result < 0){
        				bl = false;
        			}
        		}
    		}
    	}

    	return bl;
    }
    
    public boolean insertRole(String name,String remark,String roleMenus){
    	//新增角色
    	Role role = new Role();
    	String roleId = UuidUtils.uuid();
    	role.setRoleId(roleId);
    	role.setName(name);
    	role.setDes(remark);
    	role.setCreateTime(new Date());
    	boolean bl = true;
    	
    	int r =roleMapper.insertSelective(role);
    	
    	if(r > 0){
    		if(roleMenus != null && roleMenus != ""){
    			String[] menus = roleMenus.split(",");
    			for(int i = 0;i<menus.length;i++){
        			//新增角色权限
        			RoleMenu roleMenu = new RoleMenu();
        			roleMenu.setRoleId(roleId);
        			roleMenu.setMenuId(menus[i]);
        			int result = roleMenuMapper.insertSelective(roleMenu);
        			if(result < 0){
        				bl = false;
        			}
        		}
    		}
    		
    	}
    	return bl;    	
    }
    
    public Role selectByPrimaryKey(String roleId){
    	return roleMapper.selectByPrimaryKey(roleId);
    }
    //查询角色使用人数
    public int queryRoleUserNumber(String roleId){
    	return roleMapper.queryRoleUserNumber(roleId);
    }
    
    public boolean deleteRoleParamBykey(String roleId){
    	int i = 0;
    	//清除角色对应菜单
    	i = roleMenuMapper.deleteByRoleId(roleId);
    	i = roleMapper.deleteByPrimaryKey(roleId);
    	if(i>=0){
    		return true;
    	}else{
    		return false;
    	}
    	
    }

	public List<Role> queryRoleByComId(String comId) {

    	return roleMapper.queryRoleByComId(comId);
	}
}
