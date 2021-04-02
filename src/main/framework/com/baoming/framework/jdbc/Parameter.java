package com.baoming.framework.jdbc;

/**
 * Created by moloch on 2017/9/30.
 */
public class Parameter {
    private String field;
    private Object value;
    private String operator;
    /**
     *
     * @param field 数据库字段名
     * @param operator 数据库操作符 =、>=、<、like etc...
     * @param value 参数值 Object
     */
    public Parameter(){}
    public Parameter(String field, String operator, Object value) {
        super();
        this.field = field;
        this.value = value;
        this.operator = operator;
    }
    public String getField() {
        return field;
    }
    public Object getValue() {
        return value;
    }
    public String getOperator() {
        return operator;
    }

    public void setField(String field) {
        this.field = field;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }
}
