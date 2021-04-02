package com.baoming.sys.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import com.baoming.sys.domain.DictItem;
import com.baoming.sys.mapper.DictItemMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by moloch on 2017/9/28.
 */
@Transactional
public class DictItemService {
    @Autowired
    DictItemMapper dictItemMapper;

    public List<DictItem> queryDictItemForPage(Map<String, Object> params) {
        return dictItemMapper.selectDictItemForPage(params);
    }

    public DictItem queryByPrimaryKey(String dictItemId){
        return dictItemMapper.selectByPrimaryKey(dictItemId);
    }

    public int updateDictItem(DictItem dictItem) {
        return dictItemMapper.updateByPrimaryKeySelective(dictItem);
    }

    public int saveDictItem(DictItem dictItem) {
        return dictItemMapper.insertSelective(dictItem);
    }

    @Transactional
    public int deleteDictItem(String dictItemId) {
        return dictItemMapper.deleteByPrimaryKey(dictItemId);
    }

    public List<Map> queryDictItemListByVal(String val) {
        return dictItemMapper.queryDictItemListByVal(val);
    }

    public Map queryDictItemListByValMap(String val) {
        List<Map> itemMap = dictItemMapper.queryDictItemListByVal(val);
        Map maps = new HashMap();
        for(Map m:itemMap){
            maps.put(m.get("dictItemId"),m.get("dictItemName"));
        }
        return  maps;
    }
    public List<DictItem> getBrandTypeList(String goodsTypeId){
        return dictItemMapper.getBrandTypeList(goodsTypeId);
    }
    
}
