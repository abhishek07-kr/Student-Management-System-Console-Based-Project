package com.qsp.student_management_system.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class GetConnectionObject {
	
	private static final String URL="jdbc:postgresql://localhost:5432/student-management-db";
	private static final String USER="postgres";
	private static final String PWD="12345";
	
	public static Connection getConnection()
	{
		try {
			Class.forName("org.postgresql.Driver");
			Connection con=DriverManager.getConnection(URL,USER,PWD);
			return con;	
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null; 
	}

}
