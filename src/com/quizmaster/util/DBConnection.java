package com.quizmaster.util;

	import java.sql.Connection;
	import java.sql.DriverManager;

	public class DBConnection {

		private static final String DB_Driver_Name= "com.mysql.cj.jdbc.Driver";
		private static final String DB_Drival_url= "jdbc:mysql://localhost:3306/quizmaster";
		private static final String username= "root";
		private static final String password= "Mahakaal@108";
		
		public static Connection getConnection() {
			Connection con = null ;
			try {
				Class.forName(DB_Driver_Name);
				con = DriverManager.getConnection(DB_Drival_url,username,password);
			}catch(Exception e) {
				e.printStackTrace();
			}
			return con;
		}
	}


