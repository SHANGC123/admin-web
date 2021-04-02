package com.baoming.sys.domain;

import java.util.Date;

public class Role {
    private String roleId;

    private String name;

    private String des;

    private Date createTime;

    private Integer roleCount;

    private Integer baomingType;

    public Integer getbaomingType() {
        return baomingType;
    }

    public void setbaomingType(Integer baomingType) {
        this.baomingType = baomingType;
    }

    public Integer getRoleCount() {
		return roleCount;
	}

	public void setRoleCount(Integer roleCount) {
		this.roleCount = roleCount;
	}

	public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId == null ? null : roleId.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des == null ? null : des.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}