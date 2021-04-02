package com.baoming.framework.utils.redis;
/**
 * 
 *缓存key命名规范 
 *模块名:缓存数据类型(比如H 表示hashmap): 后面的是此缓存的名称
 *缓存key 变量
 */
public final class RedisKey {
 
	/**
	 *  资源上传凭证 设置有效期
	 */
	public static final String RESOUCE_FILE = "RESOURCE:FILE:S:KEY[%s]";
	
	/**
	 * 短信随机码
	 */
	public static final String USER_SMS_CODE = "USER:SMS:CODE:S:[%s]";
	
	public static final String STARTPAGE_IMAGEURL_CODE = "PAGE:IMAGEURL:LIST:S:[WG]";
	
	/**
	 * 任务超时
	 */
	public static final String JOB_TIMEOUT = "JOB:TIMEOUT:H:KEY";
	
	/**
	 * 任务即将超时
	 */
	public static final String JOB_TIMEOUT_SOON = "JOB:TIMEOUT:SOON:H:KEY";
	
	//通知公告是否已读
	public static final String NOTICE_MSG = "NOTICE:MSG:H:[%s]";
	
	public static final String JPUSH_MSG_ID = "JPUSH:MSG:ID:S:KEY[%s][%s][%s]";
	
	public static final String JPUSH_FIRST_MSG = "JPUSH:FIRST:MSG:L:KEY[%s]";
	
	//防止重复提交时间间隔判断
	public static final String LIMIT_METHOD_REPEAT="LIMIT:METHOD:REPEAT:[%s][%s]";
	
	//token值
	public static final String TOKEN_LOGIN="TOKEN:LOGIN:K:[%s]";

	//微信openId关联用户信息
	public static final String WXS_OPEN_ID = "WXS:OPEN:ID:KEY[%s]";

	//微信userId关联获取openId关联用户信息
	public static final String WXS_USER_OPEN_ID = "WXS:USER:OPEN:ID:KEY[%s]";
	//获取微信accessToken键值
	public static final String ACCESS_TOKEN = "ACCESS:TOKEN:S:KEY";

	//获取网鑫访问令牌Token键值
 
	public static final String WXEAP_TOKEN = "WXEAP:TOKEN:S:KEY";
	
	//记录手机错误次数
	public static final String PHONE_PWD_ERROR_COUNT = "PHONE:ERROR:COUNT:[%s]";
 
	
	//用户签到key键
	public static final String CHECK_CODE = "CHECK:CODE:S:KEY:[%s][%s]";
	
	//防止短时间多次发送手机短信统计
	public static final String PHONE_SMS_COUNT = "PHONE:SMS:COUNT:[%s]";
 
	//获取微信公众号支付支付信息
	public static final String PAY_UNIQUE_KEY = "PAY:UNIQUE:S:KEY[%s][%s]";
	
	//保存用户信息
	public static final String USER_INFO_NAME = "USER_INFO_[%s]_[%s]";
	//抽奖开始结束时间
	public static final String LOTTERY_TIME_KEY = "LOTTERYTIME[%s]";
}
