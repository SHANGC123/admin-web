package com.baoming.sys.mapper;

import java.util.List;

import com.baoming.sys.domain.RoleMenu;

public interface RoleMenuMapper {
    int insert(RoleMenu record);

    int insertSelective(RoleMenu record);

    int deleteByMenuId(String menuId);
    
    int deleteByRoleId(String roleId);
    
    List<RoleMenu> queryRoleMenuListByRoleId(String roleId);
}