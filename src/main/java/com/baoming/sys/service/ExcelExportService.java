package com.baoming.sys.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baoming.sys.domain.ExcelLog;
import com.baoming.sys.mapper.ExcelLogMapper;

import java.util.List;
import java.util.Map;

/**
 * @ClassName: ExcelExportService
 * @Description: TODO
 * @author Administrator
 * @date 2017年8月21日 下午2:52:31
 */
@Service
public class ExcelExportService {

	@Autowired
	ExcelLogMapper excelLogMapper;
	
	/**
	 * 查询列表
	 * @param map
	 * @return
	 */
	public  List<ExcelLog> queryExcelList(Map<String,Object> map){
		return excelLogMapper.queryExcelList(map);
	}

	public int save(ExcelLog record){
		return excelLogMapper.insert(record);
	}
	
	public  ExcelLog selectByPrimaryKey(String excelLogId){
		return excelLogMapper.selectByPrimaryKey(excelLogId);
	}

	public  int updateByPrimaryKey(ExcelLog record){
		return excelLogMapper.updateByPrimaryKey(record);
	}
	
	public int deleteByPrimaryKey(String excelLogId){
		return excelLogMapper.deleteByPrimaryKey(excelLogId);
	}
	
}
