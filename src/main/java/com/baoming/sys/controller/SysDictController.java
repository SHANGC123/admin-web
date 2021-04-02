package com.baoming.sys.controller;

import com.baoming.framework.utils.New;
import com.baoming.framework.utils.PageUtils;
import com.baoming.framework.utils.Query;
import com.baoming.framework.utils.UuidUtils;
import com.baoming.framework.web.AbstractController;
import com.baoming.framework.web.R;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.baoming.sys.domain.Dict;
import com.baoming.sys.domain.DictCategory;
import com.baoming.sys.domain.DictItem;
import com.baoming.sys.service.DictCategoryService;
import com.baoming.sys.service.DictItemService;
import com.baoming.sys.service.DictService;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by moloch on 2017/9/28.
 */
@Controller
@RequestMapping("/dict")
public class SysDictController extends AbstractController{

    @Autowired
    DictCategoryService dictCategoryService;

    @Autowired
    DictService dictService;

    @Autowired
    DictItemService dictItemService;

    /**
     * 跳转菜单列表页
     * @return
     */
    @RequestMapping("/dictCIndex")
    public String goMenuIndex(){
        return "sys/dict/dictCategoryIndex";
    }

    /**
     * 菜单列表
     * @param params
     * @return
     */
    @RequestMapping("/dictCPageData")
    @ResponseBody
    @RequiresPermissions("system:dictCPageData")
    public PageUtils listAll(@RequestParam Map<String,Object> params){
        //计算分页参数
        Query query=new Query(params);
        //通过没有分页参数来获取查询的总数量
        int count = dictCategoryService.queryDictCategoryForPage(params).size();
        List<DictCategory> dictClist = dictCategoryService.queryDictCategoryForPage(query);
        PageUtils pageUtil = new PageUtils(dictClist, count, query.getLimit(), query.getPage());
        return  pageUtil;
    }

    /**
     * 菜单编辑页面
     * @return
     */
    @RequestMapping("/goDictCSave")
    public String goMenuSave(){
        return "sys/dict/dictCategorySave";
    }

    /**
     * 菜单编辑前数据展示
     * @param dictCategoryId
     * @param model
     * @return
     */
    @RequestMapping(value = "/dictCSelect")
    public String menuSelect(String dictCategoryId, Model model) {
        model.addAttribute("dictCategory", dictCategoryService.queryByPrimaryKey(dictCategoryId));
        return "sys/dict/dictCategoryUpdate";
    }

    /**
     * 字典分类编辑
     * @param dictCategory
     * @return
     */
    @RequestMapping(value = "/dictCUpdate")
    @ResponseBody
    @RequiresPermissions("system:dictCUpdate")
    public R menuUpdate(DictCategory dictCategory) {
        return R.ok("更新成功").put("result", dictCategoryService.updateDictCategory(dictCategory));
    }

    /**
     * 字典分类保存
     * @param dictCategory
     * @param model
     * @param result
     * @return
     */
    @RequestMapping(value = "/dictCSave")
    @RequiresPermissions("system:menuSave")
    @ResponseBody
    public R menuSave(DictCategory dictCategory, Model model, BindingResult result) {
        logger.info(result.getErrorCount() + "-------------");
        logger.info("入参值:{}", dictCategory);
        dictCategory.setDcId(UuidUtils.uuid());
        dictCategoryService.saveDictCategory(dictCategory);
        return R.ok("保存成功");
    }

    @RequestMapping(value = "/dictCDelete")
    @ResponseBody
    @RequiresPermissions("system:dictCDelete")
    public R menuDelete(@RequestParam("dcId")String dcId) throws Exception {
       return R.ok("删除成功").put("dcId", dictCategoryService.deleteDictCategory(dcId));
    }

    @RequestMapping("/getAllForSelect")
    @ResponseBody
    public List<DictCategory> getAllMenu(){
        return dictCategoryService.queryDictCategoryForPage(New.map());
    }


    /**
     * 跳转字典列表页
     * @return
     */
    @RequestMapping("/dictIndex")
    public String goDictIndex(){
        return "sys/dict/dictIndex";
    }

    /**
     * 字典列表
     * @param params
     * @return
     */
    @RequestMapping("/dictPageData")
    @ResponseBody
    @RequiresPermissions("system:dictPageData")
    public PageUtils listAllDict(@RequestParam Map<String,Object> params){
        //计算分页参数
        Query query=new Query(params);
        //通过没有分页参数来获取查询的总数量
        int count = dictService.queryDictForPage(params).size();
        List<Dict> dictClist = dictService.queryDictForPage(query);
        PageUtils pageUtil = new PageUtils(dictClist, count, query.getLimit(), query.getPage());
        return  pageUtil;
    }

    /**
     * 字典编辑页面
     * @return
     */
    @RequestMapping("/goDictSave")
    public String goDictSave(){
        return "sys/dict/dictSave";
    }

    /**
     * 字典编辑前数据展示
     * @param dictId
     * @param model
     * @return
     */
    @RequestMapping(value = "/dictSelect")
    public String dictSelect(String dictId, Model model) {
        model.addAttribute("dict", dictService.queryByPrimaryKey(dictId));
        return "sys/dict/dictUpdate";
    }

    /**
     * 字典编辑
     * @param dict
     * @return
     */
    @RequestMapping(value = "/dictUpdate")
    @ResponseBody
    @RequiresPermissions("system:dictUpdate")
    public R dictUpdate(Dict dict) {
        return R.ok("更新成功").put("result", dictService.updateDict(dict));
    }

    /**
     * 字典保存
     * @param dict
     * @param model
     * @param result
     * @return
     */
    @RequestMapping(value = "/dictSave")
    @RequiresPermissions("system:dictSave")
    @ResponseBody
    public R dictSave(Dict dict, Model model, BindingResult result) {
        logger.info(result.getErrorCount() + "-------------");
        logger.info("入参值:{}", dict);
        dict.setAddedTime(new Date());
        dict.setDictId(UuidUtils.uuid());
        dictService.saveDict(dict);
        return R.ok("保存成功");
    }

    @RequestMapping(value = "/dictDelete")
    @ResponseBody
    @RequiresPermissions("system:dictDelete")
    public R dictDelete(@RequestParam("dictId")String dictId) throws Exception {
        return R.ok("删除成功").put("dictId", dictService.deleteDict(dictId));
    }




    /**
     * 跳转字典项列表页
     * @return
     */
    @RequestMapping("/dictItemIndex")
    public String goDictItemIndex(){
        return "sys/dict/dictItemIndex";
    }

    /**
     * 字典项列表
     * @param params
     * @return
     */
    @RequestMapping("/dictItemPageData")
    @ResponseBody
    @RequiresPermissions("system:dictItemPageData")
    public PageUtils listAllDictItem(@RequestParam Map<String,Object> params){
        //计算分页参数
        Query query=new Query(params);
        //通过没有分页参数来获取查询的总数量
        int count = dictItemService.queryDictItemForPage(params).size();
        List<DictItem> dictClist = dictItemService.queryDictItemForPage(query);
        PageUtils pageUtil = new PageUtils(dictClist, count, query.getLimit(), query.getPage());
        return  pageUtil;
    }

    /**
     * 字典项编辑页面
     * @return
     */
    @RequestMapping("/goDictItemSave")
    public String goDictItemSave(){
        return "sys/dict/dictItemSave";
    }

    /**
     * 字典项编辑前数据展示
     * @param dictItemId
     * @param model
     * @return
     */
    @RequestMapping(value = "/dictItemSelect")
    public String dictItemSelect(String dictItemId, Model model) {
        model.addAttribute("dictItem", dictItemService.queryByPrimaryKey(dictItemId));
        return "sys/dict/dictItemUpdate";
    }

    /**
     * 字典项编辑
     * @param dictItem
     * @return
     */
    @RequestMapping(value = "/dictItemUpdate")
    @ResponseBody
    @RequiresPermissions("system:dictItemUpdate")
    public R dictItemUpdate(DictItem dictItem) {
        return R.ok("更新成功").put("result", dictItemService.updateDictItem(dictItem));
    }

    /**
     * 字典项保存
     * @param dictItem
     * @param model
     * @param result
     * @return
     */
    @RequestMapping(value = "/dictItemSave")
    @RequiresPermissions("system:dictItemSave")
    @ResponseBody
    public R dictItemSave(DictItem dictItem, Model model, BindingResult result) {
        logger.info(result.getErrorCount() + "-------------");
        logger.info("入参值:{}", dictItem);
        dictItem.setCreateTime(new Date());
        dictItem.setCreateManagerId((String)SecurityUtils.getSubject().getSession().getAttribute("managerId"));
        dictItem.setDictItemId(UuidUtils.uuid());
        dictItemService.saveDictItem(dictItem);
        return R.ok("保存成功");
    }

    @RequestMapping(value = "/dictItemDelete")
    @ResponseBody
    @RequiresPermissions("system:dictItemDelete")
    public R dictItemDelete(@RequestParam("dictItemId")String dictItemId) throws Exception {
        return R.ok("删除成功").put("dictItemId", dictItemService.deleteDictItem(dictItemId));
    }


    @RequestMapping("/getDictForSelect")
    @ResponseBody
    public List<Dict> getDictForSelect(){
        return dictService.queryDictForPage(New.map());
    }

    @RequestMapping("/getTypeItem")
    @ResponseBody
    public List<DictItem> getTypeItem(@RequestParam("itemVal")String itemVal){
        Map<String,Object> param = new HashMap<>();
        param.put("itemVal",itemVal);
        List<DictItem> dictItemList = dictItemService.queryDictItemForPage(param);
        return dictItemList;
    }
    
}
