package com.baoming.sys.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import com.baoming.sys.domain.Menu;
import com.baoming.sys.domain.RoleCommunity;
import com.baoming.sys.domain.RoleMenu;
import com.baoming.sys.mapper.MenuMapper;
import com.baoming.sys.mapper.RoleCommunityMapper;
import com.baoming.sys.mapper.RoleMenuMapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by moloch on 2017/9/22.
 */
@Transactional
public class MenuService {

	@Autowired
	MenuMapper menuMapper;

	@Autowired
	RoleMenuMapper roleMenuMapper;

	@Autowired
	RoleCommunityMapper roleCommunityMapper;

	public List<Menu> queryMenuByManagerId(String parentId, String managerId) {
		return menuMapper.selectMenuByManagerId(parentId, managerId);
	}

	public List<Menu> queryMenuListByParentId(String parentId, String managerId) {
		return menuMapper.selectMenuListByParentId(parentId, managerId);
	}

	public Integer queryMenuForTotalPage(Integer pageSize) {
		return menuMapper.selectMenuForTotalPage(pageSize);
	}

	public List<Menu> queryMenuForPage(Map<String, Object> params) {
		return menuMapper.selectMenuForPage(params);
	}

	public Menu queryByPrimaryKey(String managerId) {
		return menuMapper.selectByPrimaryKey(managerId);
	}

	public int updateMenu(Menu menu) {
		return menuMapper.updateByPrimaryKeySelective(menu);
	}

	public int saveMenu(Menu menu) {
		menu.setCreateTime(new Date());
		String lastMenuId = menuMapper.selectLastMenuId();
		String[] pa = lastMenuId.split("m");
		int nextMenuId = Integer.parseInt(pa[1]) + 1;
		menu.setMenuId("m" + nextMenuId);
		return menuMapper.insertSelective(menu);
	}

	@Transactional
	public int deleteMenu(String menuId) {
		if (roleMenuMapper.deleteByMenuId(menuId) >= 0) {
			return menuMapper.deleteByPrimaryKey(menuId);
		} else {
			return -1;
		}
	}

	/**
	 * 查询ztree菜单树
	 * 
	 * @return
	 */
	public List<Object> queryMenuList() {

		List<Menu> list = menuMapper.queryMenuList();
		List<Object> arrayList = new ArrayList<Object>();

		for (int i = 0; i < list.size(); i++) {
			Map<String, Object> hashMap = new HashMap<String, Object>();
			hashMap.put("id", list.get(i).getMenuId());
			hashMap.put("pid", list.get(i).getParentId());
			hashMap.put("name", list.get(i).getName());
			arrayList.add(hashMap);
		}
		return arrayList;
	}
	
	public List<RoleMenu> queryRoleMenuListByRoleId(String roleId){
		return roleMenuMapper.queryRoleMenuListByRoleId(roleId);
	}
	
	public List<RoleCommunity> queryRoleCommunityListByRoleId(String roleId){
		return roleCommunityMapper.queryRoleCommunityListByRoleId(roleId);
	}

}
