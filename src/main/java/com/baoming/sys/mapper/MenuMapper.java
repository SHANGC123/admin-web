package com.baoming.sys.mapper;

import org.apache.ibatis.annotations.Param;
import com.baoming.sys.domain.Menu;

import java.util.List;
import java.util.Map;

public interface MenuMapper {
    int deleteByPrimaryKey(String menuId);

    int insert(Menu record);

    int insertSelective(Menu record);

    Menu selectByPrimaryKey(String menuId);

    int updateByPrimaryKeySelective(Menu record);

    int updateByPrimaryKey(Menu record);

    List<Menu> selectMenuByManagerId(@Param("parentId") String parentId, @Param("managerId") String managerId);

    List<Menu> selectMenuListByParentId(@Param("parentId") String parentId, @Param("managerId") String managerId);

    Integer selectMenuForTotalPage(Integer pageSize);

    List<Menu> selectMenuForPage(Map<String, Object> params);
 
    List<Menu> queryMenuList();

    String selectLastMenuId();

}