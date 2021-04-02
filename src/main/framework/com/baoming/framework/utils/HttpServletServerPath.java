/**  
* @Title:  HttpServletServerPath.java
* @Package io.renren.utils
* @Description: TODO
* @author Administrator
* @date  2017年5月26日 上午9:48:38
* @version V1.0  
* Update Logs:
* ****************************************************
* Name:
* Date:
* Description:
******************************************************
*/
package com.baoming.framework.utils;

import javax.servlet.http.HttpServletRequest;

/**
 * @ClassName: HttpServletServerPath
 * @Description: TODO
 * @author Administrator
 * @date 2017年5月26日 上午9:48:38
 */
public class HttpServletServerPath {

	
	public static String getServerPath(HttpServletRequest httpServletRequest){
		String scheme = httpServletRequest.getScheme();
	    String serverName = httpServletRequest.getServerName();
	    int port = httpServletRequest.getServerPort();
	    String path = httpServletRequest.getContextPath();
	    String basePath = scheme + "://" + serverName + ":" + port + path+"/";
		
		
		return basePath;
		
	}
}
