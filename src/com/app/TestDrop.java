package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDrop {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String url="jdbc:mysql://localhost:3306/jdbc";
		String username="Jainam";
		String password="audir8vk2003";
		
		Connection con=DriverManager.getConnection(url,username,password);
		
		String query= "drop table student";
		
		Statement statement=con.createStatement();
		
		statement.execute(query);
		
		con.close();
		
		System.out.println("Table dropped successfully");
	}

}
