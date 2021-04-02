package com.baoming.sys.mapper;


import com.baoming.sys.domain.RoleCommunity;

import java.util.List;

public interface RoleCommunityMapper {
    int insert(RoleCommunity record);

    int insertSelective(RoleCommunity record);
    
    int deleteByRoleId(String roleId);
    
    List<RoleCommunity> queryRoleCommunityListByRoleId(String roleId);
}