package com.baoming.sys.controller;

import com.baoming.framework.utils.New;
import com.baoming.framework.utils.PageUtils;
import com.baoming.framework.utils.Query;
import com.baoming.framework.web.AbstractController;
import com.baoming.framework.web.R;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.baoming.sys.domain.Manager;
import com.baoming.sys.domain.Menu;
import com.baoming.sys.service.MenuService;

import java.util.List;
import java.util.Map;

/**
 * 系统菜单
 * author:moloch
 */
@Controller
@RequestMapping(value = "/system")
public class SysRoleMenuController extends AbstractController {

	@Autowired
	MenuService menuService;

	/**
	 * 获取菜单数据 并返回给指定jsp片段
	 * @param parentId
	 * @param pageUrl
	 * @param model
	 * @return
	 */
	@RequestMapping(value = "/menuList")
	@RequiresPermissions("system:memuList")
	public String sysMenuList(@RequestParam(required = true) String parentId,@RequestParam(required = true) String pageUrl,Model model) {
		Subject subject = SecurityUtils.getSubject();
		Manager manager = (Manager) subject.getSession().getAttribute("manager");
		List<Menu> menuList = menuService.queryMenuListByParentId(parentId, manager.getManagerId());
		model.addAttribute("menuList", menuList);
		return pageUrl;
	}

	/**
	 * 跳转菜单列表页
	 * @return
	 */
	@RequestMapping("/menuIndex")
	public String goMenuIndex(){
		return "sys/menu/menuIndex";
	}

	/**
	 * 菜单列表
	 * @param params
	 * @return
	 */
	@RequestMapping("/menuPageData")
	@ResponseBody
	@RequiresPermissions("system:menuPageData")
	public PageUtils listAll(@RequestParam Map<String,Object> params){
		//计算分页参数
		Query query=new Query(params);
		//通过没有分页参数来获取查询的总数量
		int count = menuService.queryMenuForPage(params).size();
		List<Menu> menulist = menuService.queryMenuForPage(query);
		PageUtils pageUtil = new PageUtils(menulist, count, query.getLimit(), query.getPage());
		return  pageUtil;
	}

	/**
	 * 菜单编辑页面
	 * @return
	 */
	@RequestMapping("/goMenuSave")
	public String goMenuSave(){
		return "sys/menu/menuSave";
	}

	/**
	 * 菜单编辑前数据展示
	 * @param menuId
	 * @param model
	 * @return
	 */
	@RequestMapping(value = "/menuSelect")
	public String menuSelect(String menuId, Model model) {
		model.addAttribute("menu", menuService.queryByPrimaryKey(menuId));
		return "sys/menu/menuUpdate";
	}

	/**
	 * 菜单编辑
	 * @param menu
	 * @return
	 */
	@RequestMapping(value = "/menuUpdate")
	@ResponseBody
	@RequiresPermissions("system:menuUpdate")
	public R menuUpdate(Menu menu) {
		return R.ok("更新成功").put("result", menuService.updateMenu(menu));
	}

	/**
	 * 菜单保存
	 * @param menu
	 * @param model
	 * @param result
	 * @return
	 */
	@RequestMapping(value = "/menuSave")
	@RequiresPermissions("system:menuSave")
	@ResponseBody
	public R menuSave(Menu menu, Model model, BindingResult result) {
		logger.info(result.getErrorCount() + "-------------");
		logger.info("入参值:{}", menu);
		menuService.saveMenu(menu);
		return R.ok("保存成功");
	}

	@RequestMapping(value = "/menuDelete")
	@ResponseBody
	@RequiresPermissions("system:menuDelete")
	public R menuDelete(String menuId) throws Exception {
		int cnt = menuService.deleteMenu(menuId);
		if (cnt > 0) {
			return R.ok("删除成功").put("menuId", menuService.deleteMenu(menuId));
		} else {
			return R.error("删除失败！，请先删除菜单授权关系！");
		}
	}

	@RequestMapping("/getAllForSelect")
	@ResponseBody
	public List<Menu> getAllMenu(){
		return menuService.queryMenuForPage(New.map());
	}

	@RequestMapping(value = "/menuListByP")
	@RequiresPermissions("system:menuListByP")
	@ResponseBody
	public List<Menu> sysMenuListByP(@RequestParam(required = true) String parentId) {
		Subject subject = SecurityUtils.getSubject();
		Manager manager = (Manager) subject.getSession().getAttribute("manager");
		return menuService.queryMenuListByParentId(parentId, manager.getManagerId());
	}

	@RequestMapping(value = "/select")
	@ResponseBody
	public R Select(String menuId, Model model) {
		/*model.addAttribute("menuselect", sysRoleMenuService.selectByPrimaryKey(menuId));
		return "sys/excel/excelUpdate";*/
		return R.ok().put("menu", menuService.queryByPrimaryKey(menuId))	;
	}
	
	@RequestMapping(value = "/queryRoleMenu")
	@ResponseBody
	public R queryMenuList(){

		List<Object> list = menuService.queryMenuList();
		
		return R.ok().put("menuList", list);
	}

}
