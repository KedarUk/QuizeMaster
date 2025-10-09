package com.quizmaster.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.quizmaster.util.DBConnection;

public class StudentDAO {
	private static final String INSERT_QUERY = "INSERT INTO student"+ "(first_name, last_name, username, password, city, email, mobile)values"+"(?,?,?,?,?,?,?)";
	private static final String SELECT_QUERY = "SELECT * from student where username = ? and password = ?";
	Connection con =  DBConnection.getConnection();
		public void insertStudent(String first_name, String last_name, String username, String password, String city, String email, String mobile) throws SQLException {
			
			PreparedStatement ps = con.prepareStatement(INSERT_QUERY);
			ps.setString(1,first_name);
			ps.setString(2,last_name);
			ps.setString(3,username);
			ps.setString(4,password);
			ps.setString(5,city);
			ps.setString(6,email);
			ps.setString(7,mobile);
			
			
			int result = ps.executeUpdate();
			System.out.println("Registered Successfully "+result);
			}
		
			public void loginStudent(String username, String password) throws SQLException {
			try {
				PreparedStatement ps = con.prepareStatement(SELECT_QUERY);
				ps.setString(1, username);
				ps.setString(2, password);
				
				 ResultSet rs = ps.executeQuery();
				 		if(rs.next()) {
					    	System.out.println("Successfully Logged in! Welcome ");
				 		} else {
				 			System.out.println("Invalid Credentials");
				 		}  
					
			} catch (Exception e) {
				
				e.printStackTrace();
			}
		}
	}
	

