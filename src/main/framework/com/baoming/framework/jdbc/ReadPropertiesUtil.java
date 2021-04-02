package com.baoming.framework.jdbc;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;


public final class ReadPropertiesUtil {
        
	 public  static Map<String, String>  readproperties(String path){
			Properties properties = new Properties();
			Map<String, String> map=new HashMap<String, String>();
			
        	InputStream in;
			try {
				//in = new FileInputStream(path);
				in=ReadPropertiesUtil.class.getClassLoader().getResourceAsStream(path);
				
				properties.load(in);
	        	Iterator<String> it=properties.stringPropertyNames().iterator();
	        	            while(it.hasNext()){
	        	                 String key=it.next();
	        	          map.put(key, properties.getProperty(key));
	        	             
	                   }
	        	in.close();
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return map;
        	
		   
	   }
	      
}
