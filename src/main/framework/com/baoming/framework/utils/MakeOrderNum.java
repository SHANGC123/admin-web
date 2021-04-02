package com.baoming.framework.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @ClassName: MakeOrderNum
 * @CreateTime 2015年9月13日 下午4:51:02
 * @author : mayi
 * @Description: 订单号生成工具，生成非重复订单号，理论上限1毫秒1000个，可扩展
 *
 */
public class MakeOrderNum {
	/**
	 * 锁对象，可以为任意对象
	 */
	private static Object lockObj = "lockerOrder";
	/**
	 * 订单号生成计数器
	 */
	private static    int orderNumCount =1001;
	/**
	 * 每毫秒生成订单号数量最大值
	 */
	private  static int   maxPerMSECSize=2000;
	/**
	 * 生成非重复订单号，理论上限1毫秒1000个，可扩展
	 * @param tname 测试用
	 */
	public static String    makeOrderNum() {
		String finOrderNum = "";
		try {
			// 最终生成的订单号
			synchronized (lockObj) {
				// 取系统当前时间作为订单号变量前半部分，精确到毫秒
				long nowLong = Long.parseLong(new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()));
				// 计数器到最大值归零，可扩展更大，目前1毫秒处理峰值1000个，1秒100万
				if (orderNumCount >= maxPerMSECSize) {
					orderNumCount = 1001;
				}
				//组装订单号
				// String countStr=maxPerMSECSize +orderNumCount+"";String.valueOf(orderNumCount);
				 finOrderNum=nowLong+"0000"+String.valueOf(orderNumCount);
				orderNumCount++;
//				System.out.println(finOrderNum);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return  finOrderNum;
	}

	public static String    makeOrderMoreNum(String tname) {
		String finOrderNum = "";
		try {
			// 最终生成的订单号
			synchronized (lockObj) {
				// 取系统当前时间作为订单号变量前半部分，精确到毫秒
				long nowLong = Long.parseLong(new SimpleDateFormat("yyyyMMddhh").format(new Date()));
				// 计数器到最大值归零，可扩展更大，目前1毫秒处理峰值1000个，1秒100万
				if (orderNumCount >= maxPerMSECSize) {
					orderNumCount = 1001;
				}
				//组装订单号
				// String countStr=maxPerMSECSize +orderNumCount+"";String.valueOf(orderNumCount);
				 finOrderNum=tname+nowLong+String.valueOf(orderNumCount).substring(1);
				orderNumCount++;
//				System.out.println(finOrderNum);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return  finOrderNum;
	}
	
	/**
	 * 时间到分钟
	 * @param tname
	 * @return
	 */
	public static String    makeOrderMinNum(String tname) {
		String finOrderNum = "";
		try {
			// 最终生成的订单号
			synchronized (lockObj) {
				// 取系统当前时间作为订单号变量前半部分，精确到毫秒
				long nowLong = Long.parseLong(new SimpleDateFormat("yyyyMMddHHmm").format(new Date()));
				// 计数器到最大值归零，可扩展更大，目前1毫秒处理峰值1000个，1秒100万
				if (orderNumCount >= maxPerMSECSize) {
					orderNumCount = 1001;
				}
				//组装订单号
				// String countStr=maxPerMSECSize +orderNumCount+"";String.valueOf(orderNumCount);
				 finOrderNum=tname+nowLong+String.valueOf(orderNumCount).substring(1);
				orderNumCount++;
//				System.out.println(finOrderNum);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return  finOrderNum;
	}

	public static void main(String[] args) {
		// 测试多线程调用订单号生成工具
//		try {
//			for (int i = 0; i < 200; i++) {
//				Thread t1 = new Thread(new Runnable() {
//					public void run() {
//						MakeOrderNum makeOrder = new MakeOrderNum();
//						makeOrder.makeOrderNum("a");
//					}
//				}, "at" + i);
//				t1.start();
//
//				Thread t2 = new Thread(new Runnable() {
//					public void run() {
//						MakeOrderNum makeOrder = new MakeOrderNum();
//						makeOrder.makeOrderNum("b");
//					}
//				}, "bt" + i);
//				t2.start();
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		//MakeOrderNum makeOrder = new MakeOrderNum();
		 System.out.println(makeOrderNum());
//		 makeOrderNum("YX_BX");
//		for (int i = 0; i < 100; i++) {
//			makeOrderNum("YX_BX");
//			
//		}
	}

}
