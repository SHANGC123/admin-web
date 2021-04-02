package com.baoming.framework.jdbc;


import com.baoming.framework.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by moloch on 2017/9/30.
 */
public class DynamicQuery {
    private static Logger log = LoggerFactory.getLogger(DynamicQuery.class.getName());

    private String templet = " AND %s %s ?";
    private String baseSql;
    private ArrayList<Parameter> parameters = new ArrayList<Parameter>();
    private Object[] pas;
    private String orderBy;
    private String groupBy;


    public DynamicQuery() {

    }

    public void setPas(Object[] pas) {
        this.pas = pas;
    }

    /**
     * 要求baseSql带有where条件
     *
     * @param baseSql
     */
    public void setBaseSql(String baseSql) {
        this.baseSql = baseSql;
    }

    public void addParameter(Parameter parameter) {
        parameters.add(parameter);
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public void setGroupBy(String groupBy) {
        this.groupBy = groupBy;
    }

    public void addAllParameter(List<Parameter> ps) {
        parameters.addAll(ps);
    }


    public String generateSql() {
        StringBuffer buffer = new StringBuffer(baseSql);
        boolean hasLike = false;
        for (Parameter p : parameters) {
            if("like".equals(p.getOperator())){
                if(hasLike) continue;
                hasLike = true;
                buffer.append(" and (");
                for (Parameter p1 : parameters) {
                    if("like".equals(p1.getOperator())){
                        buffer.append(String.format("%s %s ? or ",p1.getField(),p1.getOperator()));
                    }
                }
                buffer.append(" 1!=1 ) ");
            }else {
                buffer.append(String.format(templet, p.getField(), p.getOperator()));
            }
        }

        if(StringUtils.isNotEmpty(groupBy) && !"null".equals(groupBy)){
            buffer.append(String.format(" group by %s ",groupBy));
        }

        if(StringUtils.isNotEmpty(orderBy) && !"null".equals(orderBy)){
            buffer.append(String.format(" order by %s ",orderBy));
        }
        return buffer.toString();
    }

    public void fillPreparedStatement(PreparedStatement pst) throws SQLException {
        int count = 1;
        if(pas != null && pas.length > 0){
            for(Object obj :pas){
                pst.setObject(count, obj);
                count++;
            }
        }

        for (Parameter p : parameters) {
            pst.setObject(count, p.getValue());
            count++;
        }
    }
}
