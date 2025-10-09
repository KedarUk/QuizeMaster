package com.quizmaster.main;

import java.sql.SQLException;
import java.util.Scanner;

import com.quizmaster.dao.StudentDAO;

public class QuizMasterMain {
	
	public static void main(String[] args) throws SQLException {
		
		System.out.println("Welcome to Quiz based application ");
		System.out.println("1.Registration");
		System.out.println("2.Login");
		System.out.println("3.Attempt quiz");
		System.out.println("Enter the choice");
		
		StudentDAO studentDAO = new StudentDAO();
		Scanner scanner = new Scanner(System.in);
		int choice = scanner.nextInt();
		switch(choice) {
		
		case 1:
		{
			System.out.println("Registration");
			
			System.out.println("Enter the First name");
			String first_name = scanner.next();
			
			System.out.println("Enter the last name");
			String last_name = scanner.next();
			
			System.out.println("Enter the username");
			String username = scanner.next();
			
			System.out.println("Enter the password");
			String password = scanner.next();
			
			System.out.println("Enter the city"); 
			String city = scanner.next();
			
			System.out.println("Enter the email");
			String email = scanner.next();
			
			System.out.println("Enter the Mobile Number");
			String mobile = scanner.next();
			
			studentDAO.insertStudent(first_name, last_name, username, password, city, email, mobile);
	}
			break ;
			
		case 2:
		{
			System.out.println("Enter the username ");
			String username = scanner.next();
			
			System.out.println("Enter the username ");
			String username1 = scanner.next();
			
			System.out.println("Enter the password ");
			String password = scanner.next();
			
			studentDAO.loginStudent(username, password);
			
		}
		
		}
		
		
		
	}
}
