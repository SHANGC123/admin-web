package com.baoming.sys.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.baoming.framework.utils.PageUtils;
import com.baoming.framework.utils.Query;
import com.baoming.framework.web.R;
import com.baoming.sys.domain.Role;
import com.baoming.sys.domain.RoleMenu;
import com.baoming.sys.service.MenuService;
import com.baoming.sys.service.RoleService;

@Controller
@RequestMapping(value="/role")
public class SysRoleController {
	
	@Autowired
	private RoleService roleService;
	
	@Autowired
	private MenuService menuService;
	
	@RequestMapping(value="/roleIndex")
	public String roleIndex(){
		return "role/roleIndex";
	}
	@RequestMapping(value="/queryRoleList")
	@ResponseBody
	public PageUtils listAll(@RequestParam Map<String,Object> param){
		Query query = new Query(param);
		
		int totalCount = roleService.queryRoleListByParam(param).size();
		
		List<Role> roleList = roleService.queryRoleListByParam(query); 
		
		PageUtils pageUtil = new PageUtils(roleList, totalCount, query.getLimit(), query.getPage());
		
		return pageUtil;
	}
	
	@RequestMapping(value="/addRole")
	public String addRole(){
		
		return "role/addRole";
	}
	@RequestMapping(value="saveRole")
	@ResponseBody
	public R saveRole(String roleId,String name,String remark,String roleMenus){
		if(roleId != null && !"".equals(roleId)){
			//修改
			boolean bl = roleService.updateRoleMenu(roleId,name,remark, roleMenus);
			if(bl == true){
				return R.ok();
			}else{
				return R.error("更新失败！");
			}
		}else{
			//新增
			boolean bl = roleService.insertRole(name, remark, roleMenus);
			if(bl == true){
				return R.ok();
			}else{
				return R.error("新增失败！");
			}
		}		
	}
	
	
	@RequestMapping(value = "/getRoleMenuInfo")
	public String getRoleInfo(String roleId,Model model){		
		//获取角色信息
		Role role = roleService.selectByPrimaryKey(roleId);
		
		List<RoleMenu> roleMenuList = menuService.queryRoleMenuListByRoleId(roleId);
		
		String roleMenus = "";
		for(int i = 0;i<roleMenuList.size();i++){
			roleMenus += roleMenuList.get(i).getMenuId() + ",";
		}

		model.addAttribute("role", role);
		model.addAttribute("roleMenus", roleMenus);
		return "role/addRole";
	}
	/**
	 * 删除角色
	 * @param roleId
	 * @return
	 */
	@RequestMapping(value = "/delRoleInfo")
	@ResponseBody
	public R delRoleInfo(String roleId){
		int number = roleService.queryRoleUserNumber(roleId);
		if(number > 0){
			return R.error("该角色正在使用中，无法删除！");
		}else{
			boolean bl = roleService.deleteRoleParamBykey(roleId);
			if(bl == true){
				return R.ok();
			}else{
				return R.error("删除失败！");
			}
		}
		
	}
	
}
