package com.baoming.framework.utils;
import java.util.UUID;

/**
 * 功能:UUID工具 Author:Huang fengge Date:2015年12月29日
 */
public class UuidUtils {
	/**
	 * 生成32位uuid
	 * 
	 * @return
	 */
	public static String uuid() {
		 return UUID.randomUUID().toString().replaceAll("-", "");
	}

	/**
	 * 以str开头的特殊编码
	 * @param str
	 * @return
	 */
	public static String uuid(String str){
		return MakeOrderNum.makeOrderMinNum(str);
	}
}
