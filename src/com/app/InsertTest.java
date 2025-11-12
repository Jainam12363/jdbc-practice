package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class InsertTest {

	public static void main(String[] args) {
		
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","Jainam","audir8vk2003");
			String query= "insert into student values(103,'madhan')";
			Statement statement= con.createStatement();
			statement.executeUpdate(query);
			con.close();
		}
		catch(ClassNotFoundException | SQLException e){
			e.printStackTrace();
		}
		System.out.println("Data added succesfully");
		
		
	}

}
