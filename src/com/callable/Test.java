package com.callable;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class Test {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the rollno: ");
		int rollno= sc.nextInt();
		
		System.out.println("Enter the name: ");
		String name= sc.next();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","Jainam","audir8vk2003");
			String query= "call insertStudentData(?, ?);";
			CallableStatement call=con.prepareCall(query);
			
			
			call.setInt(1, rollno);
			call.setString(2, name);
			
			
			//1) it was used when there was only insert query in stored procedure in mysql workbench
			
//			call.execute();
			
			
			//2) when added select statement
			ResultSet rs=call.executeQuery();
			
			while(rs.next()){
				int rn= rs.getInt(1);
				System.out.println(rn);
				String nm= rs.getString(2);
				System.out.println(nm);
				System.out.println("--------");
			}
			
			con.close();
			System.out.println("Done");
			
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
		
	}

}
