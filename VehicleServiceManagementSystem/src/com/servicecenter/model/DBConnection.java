package com.servicecenter.model;

 
	import java.sql.*;
	 
	public class DBConnection {
		
		static final String url = "jdbc:mysql://localhost:3306/servicecenter";
		static final String user ="root";
		static final String pass = "Keerthi@2002";
		
		
		public static Connection getConnection() {
			
			Connection con = null;
			
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			    con = DriverManager.getConnection(url,user,pass);
			    System.out.println("Connected....");
			}
			catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return con;
		}
	}


