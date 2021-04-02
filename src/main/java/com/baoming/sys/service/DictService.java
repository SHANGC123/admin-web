package com.baoming.sys.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import com.baoming.sys.domain.Dict;
import com.baoming.sys.mapper.DictMapper;

import java.util.List;
import java.util.Map;

/**
 * Created by moloch on 2017/9/28.
 */
@Transactional
public class DictService {
    @Autowired
    DictMapper dictMapper;

    public List<Dict> queryDictForPage(Map<String, Object> params) {
        return dictMapper.selectDictForPage(params);
    }

    public Dict queryByPrimaryKey(String dictId){
        return dictMapper.selectByPrimaryKey(dictId);
    }

    public int updateDict(Dict dict) {
        return dictMapper.updateByPrimaryKeySelective(dict);
    }

    public int saveDict(Dict dict) {
        return dictMapper.insertSelective(dict);
    }

    @Transactional
    public int deleteDict(String dictId) {
        return dictMapper.deleteByPrimaryKey(dictId);
    }

}
