package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;



import java.util.Scanner;

import com.mysql.cj.jdbc.Driver;

public class PreparedStatementTest {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		Student s=new Student();
		
		System.out.println("Enter your roll no:");
		int rollno=sc.nextInt();
		s.setRollno(rollno);

		System.out.println("Enter your name:");
		String name= sc.next();
		s.setName(name);
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","Jainam","audir8vk2003");
			String query= "insert into student values(?,?)";
			PreparedStatement ps= con.prepareStatement(query);

//			ps.setInt(1, 104); //this is entering static value
//			ps.setString(2, "Manish"); //this is entering static value
	
			ps.setInt(1,s.getRollno());
			ps.setString(2, s.getName());
			
			ps.execute();
			
			con.close();
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}

}
