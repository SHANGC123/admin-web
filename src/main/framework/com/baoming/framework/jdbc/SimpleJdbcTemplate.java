package com.baoming.framework.jdbc;

import com.baoming.framework.utils.JavaBeanUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 动态sql 拼接 动态参数
 * Created by moloch on 2017/9/30.
 */
@Component
public class SimpleJdbcTemplate {

    @Autowired
    private DataSource dataSource;
    private static Logger log = LoggerFactory.getLogger(SimpleJdbcTemplate.class.getName());

    /**
     * 返回一个List集合对象
     * 查询条件使用必须SQL 语句封装占位符必须与入参顺序一直
     * 查询条件使用必须SQL 语句封装占位符必须与入参顺序一直
     * @param sql 待执的SQL语言
     * @return
     */
    @SuppressWarnings("resource")
    public List<Map<String,Object>> queryDateTempletForList(String sql, DynamicQuery query)  {
        List<Map<String,Object>>list =new ArrayList<Map<String,Object>>();

        Connection conn = null;
        PreparedStatement stmt =  null;
        ResultSet rs=null;
        if(!StringUtils.contains(sql,"where")){
            sql += " where 1=1 ";
        }
        query.setBaseSql(sql);
        sql = query.generateSql();
        log.info("search sql: "+ sql);
        try{
            conn=dataSource.getConnection();
            try {
                stmt=conn.prepareStatement(sql);

                //填充参数列表
                query.fillPreparedStatement(stmt);
                //执行查询
                rs =stmt.executeQuery();
                stmt.setQueryTimeout(9);
                ResultSetMetaData md = rs.getMetaData();
                int columns = md.getColumnCount();
                while(rs.next()){
                    Map<String,Object> returnmap=new HashMap<String, Object>();
                    for(int i=1;i<=columns;i++){
                        String str= md.getColumnLabel(i);
                        Object object= rs.getObject(i);
                        object= rs.getObject(i)==null?"":rs.getObject(i);
                        returnmap.put((str.contains("_"))?JavaBeanUtil.toCamelCaseString(str):str, object);
                    }
                    list.add(returnmap);
                }

            }catch (Exception e) {
                log.error("数据库 获取异常：{}", StringUtil.getMysqlExceptionMes(e));
            }
        } catch (Exception e) {
            log.error("数据库 获取异常：{}", StringUtil.getMysqlExceptionMes(e));
        }finally{
            try {
                if(rs != null){rs.close();}

            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                if(stmt != null){stmt.close();}
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                if(conn != null){conn.close();}

            } catch (Exception e2) {
                e2.printStackTrace();

            }
        }

        return list;
    }

}
