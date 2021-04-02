package com.baoming.framework.utils;
import java.util.HashMap;
import java.util.Map;


/**
 * 项目所需静态常量统计
 * @author Administrator
 *
 */
public class Constants {  
	
	public static  Map<String,String> mapConstant=new HashMap<String,String>();
	
	/** 业务返回码（成功）*/
	public final static int STATUS_SUCCESS = 1;
	/** 业务返回码（未知错误）*/
	public final static int STATUS_ERROR_UNKNOWN = 0;
	/** 业务返回码（输入参数格式不正确）*/
	public final static int STATUS_ERROR_PARAM = 2;
	/** 业务返回码（业务服务组件调用失败）*/
	public final static int STATUS_ERROR_CALL = 3;
	/** 业务返回码（数据库连接失败）*/
	public final static int STATUS_ERROR_DATABASE = 4;
	/** 业务返回码（数据库操作失败）*/
	public final static int STATUS_ERROR_SQL = 5;
	/**
	 *  1** 相关用户行为方面的提示
	 */
	public final static int STATUS_ERROR_CHECKCODE_OUT = 100;
	/** 业务返回码（验证码不正确）*/
	public final static int STATUS_ERROR_CHECKCODE = 101;
	/** 业务返回码（密码错误）*/
	public final static int STATUS_ERROR_PASSWORD = 102;
	/** 业务返回码（手机号或密码错误）*/
	public final static int STATUS_ERROR_ACCOUNT_PASSWORD =103;
	/** 业务返回码（手机号已存在）*/
	public final static int STATUS_ERROR_EXIST = 104;
	/** 业务返回码（密码确认错误）*/
	public final static int STATUS_ERROR_REPASSWORD = 105;
	/** 业务返回码（重复发送）*/
	public final static int STATUS_REQUEST_ENOUGH = 106;
	/** 业务返回码（不存在）*/
	public final static int STATUS_NOT_EXIST = 107;
	/** 业务返回码（存在）*/
	public final static int STATUS_IS_EXIST = 108;
	/** 业务返回码（存在）*/
	public final static int STATUS_ERROR_TIMEOUT = 109;
	/** 业务返回码（token不存在）*/
	public final static int TOKEN_NOT_EXIST = 110;
	/** 业务返回码（被限制黑名单）*/
	public final static int STATUS_LIMIT_BLACKLIST = 111;
	/** 业务返回码  （连续5次输入错入密码，跳转找回页面）*/
	public final static int STATUS_ERROR_PASSWORD_BACK = 112;
	/** 业务返回码  （账户被禁用）*/
	public final static int STATUS_ERROR_ACCOUNT_DISABLED = 113;
	/** 业务返回码  （验证码失效）*/
	public final static int STATUS_ERROR_CHECKCODE_FAILURE = 114;
	/** 业务返回码  （用户验证错误）*/
	public final static int STATUS_ERROR_VERIFICATION = 115;
	/** 业务返回码  （用户验证页面）*/
	public final static int STATUS_USER_VERIFICATION = 116;
	/**
	 * 参数不规范
	 */
	public final static int STATUS_NOTSPECS_PARAM = 117;

	/**
	 * 参数token校验
	 */
	public final static int STATUS_NOTSPECS_PARAM_TOKEN = 118;

	
	public final static String NEW_REPAIR = "newRepair"; 
	
	public final static String SEND_MES = "sendMes";
}