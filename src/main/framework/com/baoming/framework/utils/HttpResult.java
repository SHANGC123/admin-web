package com.baoming.framework.utils;
/**
 * 
 * 功能:构造返回
 * Author:Huang fengge
 * Date:2015年12月29日
 */
public class HttpResult {

	//返回的HTTP状态码
	private int statusCode;
	//返回的响应结构
	private String result;

	public HttpResult(int statusCode, String result){
		this.statusCode = statusCode;
		this.result = result;
	}

	public int getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
}
