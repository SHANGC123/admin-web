package com.baoming.sys.mapper;


import com.baoming.sys.domain.ExcelLog;

import java.util.List;
import java.util.Map;

public interface ExcelLogMapper {
    int deleteByPrimaryKey(String excelLogId);

    int insert(ExcelLog record);

    int insertSelective(ExcelLog record);

    ExcelLog selectByPrimaryKey(String excelLogId);

    int updateByPrimaryKeySelective(ExcelLog record);

    int updateByPrimaryKey(ExcelLog record);

    List<ExcelLog> queryExcelList(Map<String, Object> map);

    int queryExcelListCount(Map<String, Object> map);
}