package com.baoming.sys.mapper;


import com.baoming.sys.domain.Manager;

import java.util.List;
import java.util.Map;

/**
 * 管理人员Mapper层
 * Created by tdk on 17/9/20.
 */
public interface ManagerMapper {

    int deleteByPrimaryKey(String managerId);

    int insert(Manager record);

    int insertSelective(Manager record);

    Manager selectByPrimaryKey(String managerId);

    int updateByPrimaryKeySelective(Manager record);

    int updateByPrimaryKey(Manager record);

    Manager selectManagerByPhone(String phone);

    List<String> selectMenuListByManagerId(String managerId);
    
    List<Manager> queryManagerListByParam(Map<String, Object> paramMap);

    int checkPhone(Map<String, Object> paramMap);

    List<Manager> selectManagerList();

    List<Manager> selectFinanceManager();
}
