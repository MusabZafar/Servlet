package com.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import org.apache.jasper.tagplugins.jstl.core.Catch;

public class DbUtil {
	public static Connection getConnection(User user){
	String url= "jdbc:postgresql://localhost:5432/Loginuser";
	String username="postgres";
	String password="postgres";
	
	private Connection connection=null;
	
		Class.forName("org.postgresql.Driver");
		connection=DriverManager.getConnection(url,username,password);
		if(connection!=null) {
			System.out.println("Connection Successfuly..");
		}else {
			System.out.println("Something wRONG....");
		}
		
		return connection;
	}
}

	
	
}
