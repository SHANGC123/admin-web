package com.baoming.framework.utils;

import org.apache.http.*;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLContextBuilder;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.net.ssl.SSLContext;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.*;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 
 * 功能:调用发送http请求
 * Author:Huang fengge
 * Date:2015年12月29日
 */
public final class HttpUtil {

	private static Logger log = LoggerFactory.getLogger(HttpUtil.class);
	private static final String CONTENT_ENCODING_UTF8 = "UTF-8";
	private static final String CONTENT_TYPE_JSON = "application/json";
	private static final String CONTENT_TYPE_JSON_TWO = "application/x-www-form-urlencoded";

	public static HttpResult httpGetURI(String url) throws ClientProtocolException, IOException, URISyntaxException{
			URL httpurl = new URL(url);
			URI uri = new URI(httpurl.getProtocol(), httpurl.getHost(), httpurl.getPath(), httpurl.getQuery(), null);
			HttpClient httpClient = HttpClients.createDefault();
			HttpGet get = new HttpGet(uri) ;
			get.setHeader("param", "json"); //采用json 和general   json格式传递参数或者常规的post
			get.setHeader("timestamp", String.valueOf(System.currentTimeMillis()/1000)); //采用json 传递参数 限定一秒内只能一次请求
			get.setHeader("terminal","PC"); //请求数据来源  PC APP
			get.setHeader("IdentityKey","-"); //标识身份唯一码 ＩＭＥＩ或 唯一标识符
			HttpResponse result = httpClient.execute(get);
			HttpEntity entity = result.getEntity();
			get.releaseConnection();
			return new HttpResult(result.getStatusLine().getStatusCode(), EntityUtils.toString(entity, CONTENT_ENCODING_UTF8));
	}

	public static String httpPost(String url, String json) {
		OutputStreamWriter out = null;
		BufferedReader in = null;
		String rs="";
		try {
			URL uri = new URL(url);// 创建连接
			HttpURLConnection connection = (HttpURLConnection) uri.openConnection();
			connection.setDoOutput(true);
			connection.setDoInput(true);
			connection.setUseCaches(false);
			connection.setInstanceFollowRedirects(true);
			connection.setRequestMethod("POST"); // 设置请求方式
			connection.setRequestProperty("Accept", "application/json"); // 设置接收数据的格式
			connection.setRequestProperty("Content-Type", "application/json"); // 设置发送数据的格式
			connection.connect();
			out = new OutputStreamWriter(connection.getOutputStream(), "UTF-8"); // utf-8编码
			out.append(json);
			out.flush();
			out.close();
			// 读取响应
			if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {
				StringBuffer content = new StringBuffer();
				String tempStr = null;
				in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
				while ((tempStr = in.readLine()) != null) {
					content.append(tempStr);
				}
				rs = content.toString();
			}
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try{
				in.close();
				out.close();
			}catch (Exception e){
				e.printStackTrace();
			}
		}
		return rs;
	}

	public static HttpResult httpGet(String url) throws ClientProtocolException, IOException{
		HttpClient httpClient = HttpClients.createDefault();
        HttpGet get = new HttpGet(url);
        get.setHeader("param", "json"); //采用json 和general   json格式传递参数或者常规的post
        get.setHeader("timestamp", String.valueOf(System.currentTimeMillis()/1000)); //采用json 传递参数 限定一秒内只能一次请求
        get.setHeader("terminal","PC"); //请求数据来源  PC APP
        get.setHeader("IdentityKey","-"); //标识身份唯一码 ＩＭＥＩ或 唯一标识符
        HttpResponse result = httpClient.execute(get);
        HttpEntity entity = result.getEntity();
        get.releaseConnection();
        return new HttpResult(result.getStatusLine().getStatusCode(), EntityUtils.toString(entity, CONTENT_ENCODING_UTF8));
        
	}
	
	/**
	 * http方式POST
	 * @param url
	 * @param json
	 * @return
	 * @throws IOException 
	 */
    public static HttpResult httpGetWX(String url) throws IOException{
    	RequestConfig config = RequestConfig.custom().setConnectTimeout(60000).setSocketTimeout(15000).build();
    	HttpGet get = new HttpGet(url);
    	CloseableHttpClient closeablehttpClient = null;
		CloseableHttpResponse result = null;
    	try {
			closeablehttpClient = HttpClientBuilder.create().setDefaultRequestConfig(config).build();
			result=closeablehttpClient.execute(get);
			 int statusCode = result.getStatusLine().getStatusCode();
		     if (statusCode == HttpStatus.SC_OK) {
		    	 return new HttpResult(result.getStatusLine().getStatusCode(), EntityUtils.toString(result.getEntity(), CONTENT_ENCODING_UTF8));
	           }else {
	        	   get.abort();
	        	   log.info("HttpClient,error status code :",statusCode);
	               throw new RuntimeException("HttpClient,error status code :" + statusCode);
	               
			}  
		} catch (Exception e) {
			e.printStackTrace();
		}finally{
			 if (result != null) {
	                try {
	                	result.close();
	                } catch (IOException e) {
	                    e.printStackTrace();
	                }
	            }
			 if (closeablehttpClient != null) {
	                try {
	                	closeablehttpClient.close();
	                } catch (IOException e) {
	                    e.printStackTrace();
	                }
	            }
		}
		return new HttpResult(0, null);
    }
	/**
	 * http方式POST
	 * @param url
	 * @param json
	 * @return
	 * @throws IOException 
	 */
    public static String httpJsonPost(String url, String json) throws IOException{
        return jsonPost(HttpClients.createDefault(), new HttpPost(url), json);
    }
    /**
	 * http方式POST
	 * @param url
	 * @param json
	 * @return
	 * @throws IOException 
	 */
    public static HttpResult httpJsonPost2(String url, String json) throws IOException{
    	HttpClient httpClient = HttpClients.createDefault();
    	HttpPost httpPost = new HttpPost(url);
    	httpPost.setHeader("param", "json"); //采用json 和general   json格式传递参数或者常规的post
/*    	httpPost.setHeader("requestUUID", String.valueOf(System.currentTimeMillis()/1000)); //采用json 传递参数 限定一秒内只能一次请求
    	httpPost.setHeader("terminal","Android"); //请求数据来源
    	httpPost.setHeader("identityKey","-"); //标识身份唯一码 ＩＭＥＩ或 唯一标识符 默认值为 "-"
*/    	if (null != json) {
            StringEntity entity = new StringEntity(json, CONTENT_ENCODING_UTF8);
            entity.setContentEncoding(CONTENT_ENCODING_UTF8);
            entity.setContentType(CONTENT_TYPE_JSON);
            httpPost.setEntity(entity);
        }
        HttpResponse result = httpClient.execute(httpPost);
        HttpEntity entity = result.getEntity();
        httpPost.releaseConnection();
        return new HttpResult(result.getStatusLine().getStatusCode(), EntityUtils.toString(entity, CONTENT_ENCODING_UTF8));
    }
    
    /**
	 * http方式POST
	 * @param url
	 * @param json
	 * @return
	 * @throws IOException 
	 */
    public static HttpResult httpJsonPost3(String url, String json, Map<String, Object> map) throws IOException{
    	RequestConfig config = RequestConfig.custom().setConnectTimeout(60000).setSocketTimeout(30000).build();
    	HttpPost httpPost = new HttpPost(url);
    	CloseableHttpClient closeablehttpClient = null;
		CloseableHttpResponse result = null;
    	httpPost.setHeader("param", "json"); //采用json 和general   json格式传递参数或者常规的post
    //	httpPost.setHeader("requestUUID", map.get("requestUUID").toString()); //采用json 传递参数 限定一秒内只能一次请求
    //	httpPost.setHeader("terminal",map.get("terminal").toString()); //请求数据来源
    //	httpPost.setHeader("identityKey",map.get("identityKey").toString()); //标识身份唯一码 ＩＭＥＩ或 唯一标识符 默认值为 "-"
    	try {
			closeablehttpClient = HttpClientBuilder.create().setDefaultRequestConfig(config).build();
			if (null != json) {
	            StringEntity entity = new StringEntity(json, CONTENT_ENCODING_UTF8);
	            entity.setContentEncoding(CONTENT_ENCODING_UTF8);
	            entity.setContentType(CONTENT_TYPE_JSON);
	            httpPost.setEntity(entity);
	        }
			result=closeablehttpClient.execute(httpPost);
			 int statusCode = result.getStatusLine().getStatusCode();
		     if (statusCode == HttpStatus.SC_OK) {
		    	 return new HttpResult(result.getStatusLine().getStatusCode(), EntityUtils.toString(result.getEntity(), CONTENT_ENCODING_UTF8));
	           }else {
	        	   httpPost.abort();
	        	   log.info("HttpClient,error status code :",statusCode);
	               throw new RuntimeException("HttpClient,error status code :" + statusCode);
	               
			}  
		} catch (Exception e) {
			e.printStackTrace();
		}finally{
			 if (result != null) {
	                try {
	                	result.close();
	                } catch (IOException e) {
	                    e.printStackTrace();
	                }
	            }
			 if (closeablehttpClient != null) {
	                try {
	                	closeablehttpClient.close();
	                } catch (IOException e) {
	                    e.printStackTrace();
	                }
	            }
		}
		return new HttpResult(0, null);
    }
    /**
     * https方式POST
     * @param url
     * @param json
     * @return
     * @throws IOException 
     */
    public static String httpsslJsonPost(String url, String json) throws IOException{
        return jsonPost(createSSLClientDefault(), new HttpPost(url), json);
    }
    
    public static String httpJsonPostWxEpa(String url, Map<String, Object> map) throws IOException{
    	HttpClient httpClient = HttpClients.createDefault();
    	HttpPost httpPost = new HttpPost(url);
    	
    	//创建HttpClientBuilder  
        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        //HttpClient  
        CloseableHttpClient closeableHttpClient = httpClientBuilder.build();
    	try{
        	StringBuilder sb = new StringBuilder();
        	if (map != null && map.size() > 0) {
        		for(String key:map.keySet()){
        			if (sb.length() > 0){
        				sb.append("&");
        			}
                    sb.append(key + "=" + String.valueOf(map.get(key)));
        		}
        		
                StringEntity entity = new StringEntity(sb.toString(), CONTENT_ENCODING_UTF8);
                entity.setContentEncoding(CONTENT_ENCODING_UTF8);
                entity.setContentType(CONTENT_TYPE_JSON);
                httpPost.setEntity(entity);
            }
            HttpResponse result = httpClient.execute(httpPost);
            log.info(sb.toString() + ", resultStatusCode:" + result.getEntity());
            return EntityUtils.toString(result.getEntity(), CONTENT_ENCODING_UTF8);
    	}catch(Exception ex){
    		ex.printStackTrace();
    	}finally{
    		httpPost.releaseConnection();
    		closeableHttpClient.close();
    	}
    	return null;
    }
    
    public static String jsonPost(HttpClient httpClient, HttpPost httpPost, String json) throws IOException{
        if (null != json) {
            StringEntity entity = new StringEntity(json, CONTENT_ENCODING_UTF8);
            entity.setContentEncoding(CONTENT_ENCODING_UTF8);
            entity.setContentType(CONTENT_TYPE_JSON);
            httpPost.setEntity(entity);
        }
        HttpResponse result = httpClient.execute(httpPost);
        HttpEntity entity = result.getEntity();
        String response = EntityUtils.toString(entity, CONTENT_ENCODING_UTF8);
        log.info(json + ", resultStatusCode:" + result.getStatusLine().getStatusCode());
        httpPost.releaseConnection();
        return response;
    }
    
    public static int jsonPostStatus(HttpClient httpClient, HttpPost httpPost, String json) throws IOException{
        if (null != json) {
            StringEntity entity = new StringEntity(json, CONTENT_ENCODING_UTF8);
            entity.setContentEncoding(CONTENT_ENCODING_UTF8);
            entity.setContentType(CONTENT_TYPE_JSON);
            httpPost.setEntity(entity);
        }
        HttpResponse result = httpClient.execute(httpPost);
        //System.out.println("返回状态码:" + result.getStatusLine().getStatusCode());
        //EntityUtils.toString(result.getEntity(), CONTENT_ENCODING_UTF8);
        httpPost.releaseConnection();
        return result.getStatusLine().getStatusCode();
    }
    /**
     * postForm请求
     * @param url
     * @param params
     * @return
     * @throws ParseException
     * @throws IOException
     */
    public static HttpResult postForm(String url, Map<String, Object> params) throws ParseException, IOException{
    	HttpClient httpClient = HttpClients.createDefault();
    	HttpPost httpost = new HttpPost(url);
        List<NameValuePair> nvps = new ArrayList <NameValuePair>();
          
        Set<String> keySet = params.keySet();  
        for(String key : keySet) {  
        	if(null != params.get(key)){
        		nvps.add(new BasicNameValuePair(key, params.get(key).toString()));
        	}
        }
        httpost.setEntity(new UrlEncodedFormEntity(nvps, CONTENT_ENCODING_UTF8));
        HttpResponse result = httpClient.execute(httpost);
        httpost.releaseConnection();
        return new HttpResult(result.getStatusLine().getStatusCode(), EntityUtils.toString(result.getEntity(), CONTENT_ENCODING_UTF8));
    } 
    
    public static CloseableHttpClient createSSLClientDefault() {
		try {
			SSLContext sslContext = new SSLContextBuilder().loadTrustMaterial(null, new TrustStrategy() {
						// 信任所有
						public boolean isTrusted(X509Certificate[] chain,
								String authType) throws CertificateException {
							return true;
						}
					}).build();
			SSLConnectionSocketFactory sslsf = new SSLConnectionSocketFactory(sslContext);
			return HttpClients.custom().setSSLSocketFactory(sslsf).build();
		} catch (KeyManagementException e) {
			e.printStackTrace();
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		} catch (KeyStoreException e) {
			e.printStackTrace();
		}
		return HttpClients.createDefault();
	}
  /*  public static String jsonAsyncPost(String url, String json){
    	CloseableHttpAsyncClient httpclient = HttpAsyncClients.createDefault();
    	HttpPost httpPost = new HttpPost(url);
    	String str = "";
	  	try {
	  		httpclient.start();
	  		if (null != json) {
	            //解决中文乱码问题
	            StringEntity entity = new StringEntity(json, CONTENT_ENCODING_UTF8);
	            entity.setContentEncoding(CONTENT_ENCODING_UTF8);
	            entity.setContentType(CONTENT_TYPE_JSON);
	            httpPost.setEntity(entity);
	        }
	  		Future<HttpResponse> future = httpclient.execute(httpPost, null);
	  		HttpResponse response = future.get();// 获取结果
	  		str = EntityUtils.toString(response.getEntity(), CONTENT_ENCODING_UTF8);
	  		System.out.println(str);
	  	} catch (ParseException | InterruptedException | ExecutionException | IOException e) {
			e.printStackTrace();
		} finally {
	  		try {
	  			httpPost.releaseConnection();
				httpclient.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
	  	}
	  	return str;
    }*/
    /**
	 * 构造通用参数timestamp、sig和respDataType
	 * 
	 * @return
	 */
/*	public static String createCommonParam()
	{
		// 时间戳
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
		String timestamp = sdf.format(new Date());

		// 签名
		String sig = DigestUtils.md5Hex(Config.ACCOUNT_SID + Config.AUTH_TOKEN + timestamp);

		return "&timestamp=" + timestamp + "&sig=" + sig + "&respDataType=" + Config.RESP_DATA_TYPE;
	}*/

	/**
	 * post请求
	 * 
	 * @param url
	 *            功能和操作
	 * @param body
	 *            要post的数据
	 * @return
	 * @throws IOException
	 */
	public static String post(String url, String body)
	{
		System.out.println("url:" + System.lineSeparator() + url);
		System.out.println("body:" + System.lineSeparator() + body);
		OutputStreamWriter out = null;
		BufferedReader in = null;

		String result = "";
		try
		{
			URL realUrl = new URL(url);
			URLConnection conn = realUrl.openConnection();

			// 设置连接参数
			conn.setDoOutput(true);
			conn.setDoInput(true);
			conn.setConnectTimeout(5000);
			conn.setReadTimeout(20000);

			// 提交数据
			out = new OutputStreamWriter(conn.getOutputStream(), "UTF-8");
			out.write(body);
			out.flush();

			// 读取返回数据
			in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
			String line = "";
			boolean firstLine = true; // 读第一行不加换行符
			while ((line = in.readLine()) != null)
			{
				if (firstLine)
				{
					firstLine = false;
				} else
				{
					result += System.lineSeparator();
				}
				result += line;
			}
		} catch (Exception e)
		{
			e.printStackTrace();
		}finally {
			try {
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			try {
				in.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return result;
	}

	/**
	 * 回调测试工具方法
	 * 
	 * @param url
	 * @param reqStr
	 * @return
	 */
	public static String postHuiDiao(String url, String body)
	{
		String result = "";
		OutputStreamWriter out = null;
		BufferedReader in = null;
		try
		{
			URL realUrl = new URL(url);
			URLConnection conn = realUrl.openConnection();

			// 设置连接参数
			conn.setDoOutput(true);
			conn.setDoInput(true);
			conn.setConnectTimeout(5000);
			conn.setReadTimeout(20000);

			// 提交数据
			out = new OutputStreamWriter(conn.getOutputStream(), "UTF-8");
			out.write(body);
			out.flush();

			// 读取返回数据
			in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
			String line = "";
			boolean firstLine = true; // 读第一行不加换行符
			while ((line = in.readLine()) != null)
			{
				if (firstLine)
				{
					firstLine = false;
				} else
				{
					result += System.lineSeparator();
				}
				result += line;
			}
		} catch (Exception e)
		{
			e.printStackTrace();
		}finally {
				try {
					out.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
				try {
					in.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
		}
		return result;
	}
}
