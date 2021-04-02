package com.baoming.sys.mapper;

import com.baoming.sys.domain.DictCategory;

import java.util.List;
import java.util.Map;

public interface DictCategoryMapper {
    int deleteByPrimaryKey(String dcId);

    int insert(DictCategory record);

    int insertSelective(DictCategory record);

    DictCategory selectByPrimaryKey(String dcId);

    int updateByPrimaryKeySelective(DictCategory record);

    int updateByPrimaryKey(DictCategory record);

    List<DictCategory> selectDictCategoryForPage(Map<String, Object> params);
}