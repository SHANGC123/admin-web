package com.baoming.framework.jdbc;

//数据库连接池  单例模式

import org.springframework.beans.factory.annotation.Autowired;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 采用 高性能数据库连接池  druid 数据源
 *
 */
public final class ConnectionManager {
    private static ConnectionManager instance;
    @Autowired
    private DataSource dataSource;

    /**
     * 进行线程同步
     * 需要在创建类的时候进行同步，所以只要将创建和getInstance()分开，单独为创建加synchronized关键字
     */
    private static synchronized void syncInit() {  
        if (instance == null) {  
        	 try {
                 instance = new ConnectionManager();
             } catch (Exception e) {
                 e.printStackTrace();
             }  
        }  
    }  
    
    
    public  static  final ConnectionManager getInstance()   {
        if (instance == null) {
        	syncInit(); 
        }
        return instance;
    }

    public synchronized final Connection getConnection(String ...mes) throws SQLException {
    	Connection con = null;
        try {
				  con = dataSource.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
            con=dataSource.getConnection();//重新获取数据库链接
        }
        return con;
    }

}
