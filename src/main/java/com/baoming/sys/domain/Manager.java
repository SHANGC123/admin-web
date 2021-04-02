package com.baoming.sys.domain;

import java.util.Date;

/**
 * 员工
 * author:moloch
 */
public class Manager {
	
    private String managerId;

    private String roleId;

    private Integer type;

    private Integer employeeInfoId;

    private Integer proId;

    private String nickName;

    private String password;

    private String remark;

    private String createManagerId;

    private Date createTime;

    private String phone;

    private Integer status;

    private String baomingWorkId;

    private String baomingWorkName;

    private Integer baomingFinance;

    private String imageUrl;

    private Integer baomingSex;

    //VO字段
    private String comName;

    private String roleName;

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Integer getbaomingSex() {
        return baomingSex;
    }

    public void setbaomingSex(Integer baomingSex) {
        this.baomingSex = baomingSex;
    }

    public String getComName() {
		return comName;
	}

	public void setComName(String comName) {
		this.comName = comName;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getManagerId() {
        return managerId;
    }

    public void setManagerId(String managerId) {
        this.managerId = managerId == null ? null : managerId.trim();
    }

    public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId == null ? null : roleId.trim();
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getEmployeeInfoId() {
        return employeeInfoId;
    }

    public void setEmployeeInfoId(Integer employeeInfoId) {
        this.employeeInfoId = employeeInfoId;
    }

    public Integer getProId() {
        return proId;
    }

    public void setProId(Integer proId) {
        this.proId = proId;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName == null ? null : nickName.trim();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password == null ? null : password.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public String getCreateManagerId() {
        return createManagerId;
    }

    public void setCreateManagerId(String createManagerId) {
        this.createManagerId = createManagerId == null ? null : createManagerId.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone == null ? null : phone.trim();
    }

    public String getbaomingWorkId() {
        return baomingWorkId;
    }

    public void setbaomingWorkId(String baomingWorkId) {
        this.baomingWorkId = baomingWorkId;
    }

    public String getbaomingWorkName() {
        return baomingWorkName;
    }

    public void setbaomingWorkName(String baomingWorkName) {
        this.baomingWorkName = baomingWorkName;
    }

    public Integer getbaomingFinance() {
        return baomingFinance;
    }

    public void setbaomingFinance(Integer baomingFinance) {
        this.baomingFinance = baomingFinance;
    }
}