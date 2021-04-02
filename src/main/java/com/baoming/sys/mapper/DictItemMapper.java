package com.baoming.sys.mapper;

import com.baoming.sys.domain.DictItem;

import java.util.List;
import java.util.Map;

public interface DictItemMapper {
    int deleteByPrimaryKey(String dictItemId);

    int insert(DictItem record);

    int insertSelective(DictItem record);

    DictItem selectByPrimaryKey(String dictItemId);

    int updateByPrimaryKeySelective(DictItem record);

    int updateByPrimaryKey(DictItem record);

    List<DictItem> selectDictItemForPage(Map<String, Object> params);

    List<Map> queryDictItemListByVal(String val);
    
    List<DictItem> getBrandTypeList(String goodsTypeId);
}