package com.codegnan.movie;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String jdbc_url="jdbc:mysql://localhost:3306/pictures";
	private static final String userName="root";
	private static final String password="root";
	
	public static Connection getConnection()throws SQLException{
		return DriverManager.getConnection(jdbc_url, userName, password);
	}

}
