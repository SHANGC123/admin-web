package com.baoming.sys.mapper;

import com.baoming.sys.domain.Role;

import java.util.List;
import java.util.Map;


public interface RoleMapper {
    int deleteByPrimaryKey(String roleId);

    int insert(Role record);

    int insertSelective(Role record);

    Role selectByPrimaryKey(String roleId);

    int updateByPrimaryKeySelective(Role record);

    int updateByPrimaryKey(Role record);
    //查询所有角色
    List<Role> queryRoleList();
    
    List<Role> queryRoleListByParam(Map<String, Object> paramMap);
    
    //查询用户使用人数
    int queryRoleUserNumber(String roleId);

    List<Role> queryRoleByComId(String comId);
}