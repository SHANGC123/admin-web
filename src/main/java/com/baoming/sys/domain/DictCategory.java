package com.baoming.sys.domain;

public class DictCategory {
    private String dcId;

    private String dcPid;

    private String name;

    private String dsc;

    public String getDcId() {
        return dcId;
    }

    public void setDcId(String dcId) {
        this.dcId = dcId == null ? null : dcId.trim();
    }

    public String getDcPid() {
        return dcPid;
    }

    public void setDcPid(String dcPid) {
        this.dcPid = dcPid == null ? null : dcPid.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    public String getDsc() {
        return dsc;
    }

    public void setDsc(String dsc) {
        this.dsc = dsc == null ? null : dsc.trim();
    }
}