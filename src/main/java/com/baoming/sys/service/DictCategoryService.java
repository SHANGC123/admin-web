package com.baoming.sys.service;

import com.baoming.sys.mapper.DictCategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import com.baoming.sys.domain.DictCategory;

import java.util.List;
import java.util.Map;

/**
 * Created by moloch on 2017/9/22.
 */
@Transactional
public class DictCategoryService {

    @Autowired
    DictCategoryMapper dictCategoryMapper;

    public List<DictCategory> queryDictCategoryForPage(Map<String, Object> params) {
        return dictCategoryMapper.selectDictCategoryForPage(params);
    }

    public DictCategory queryByPrimaryKey(String dictCategoryId){
        return dictCategoryMapper.selectByPrimaryKey(dictCategoryId);
    }

    public int updateDictCategory(DictCategory dictCategory) {
        return dictCategoryMapper.updateByPrimaryKeySelective(dictCategory);
    }

    public int saveDictCategory(DictCategory dictCategory) {
        return dictCategoryMapper.insertSelective(dictCategory);
    }

    @Transactional
    public int deleteDictCategory(String dictCategoryId) {
        return dictCategoryMapper.deleteByPrimaryKey(dictCategoryId);
    }
}
