package com.baoming.sys.domain;

import java.util.Date;

public class QiniuImg {
    private String qiniuImgId;

    private String url;

    private Date createTime;

    public String getQiniuImgId() {
        return qiniuImgId;
    }

    public void setQiniuImgId(String qiniuImgId) {
        this.qiniuImgId = qiniuImgId == null ? null : qiniuImgId.trim();
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url == null ? null : url.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}