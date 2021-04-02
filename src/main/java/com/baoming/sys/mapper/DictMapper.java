package com.baoming.sys.mapper;

import com.baoming.sys.domain.Dict;

import java.util.List;
import java.util.Map;

public interface DictMapper {
    int deleteByPrimaryKey(String dictId);

    int insert(Dict record);

    int insertSelective(Dict record);

    Dict selectByPrimaryKey(String dictId);

    int updateByPrimaryKeySelective(Dict record);

    int updateByPrimaryKey(Dict record);

    List<Dict> selectDictForPage(Map<String, Object> params);
}