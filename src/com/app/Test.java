package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class Test {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		//Step1: Load the driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Step2: Establish connection with database
		String url="jdbc:mysql://localhost:3306/jdbc";
		String username="Jainam";
		String password="audir8vk2003";
		
		Connection con=DriverManager.getConnection(url, username, password);
		
		//Step3: Construct the sql query
		String query= "Create table Student(rollno int primary key, name varchar(45))";
		
		//Step4: Create the object of statement
		Statement statement=con.createStatement();
		
		//Step5: Submit the SQL query
		statement.execute(query);
		
		//Step6: Close the connection
		con.close();
		
		System.out.println("Table created successfully");
	}

}
