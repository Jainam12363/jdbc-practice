package com.callable;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class addTwo {

	public static void main(String[] args) {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","Jainam","audir8vk2003");
			String query= "call addtwonumbers(?, ?, ?);";
			
			CallableStatement call=con.prepareCall(query);
			
			call.setInt(1, 100);
			call.setInt(2,200);
			
			call.registerOutParameter(3, Types.INTEGER);
			
			call.execute();
			
			int result=call.getInt(3);
			System.out.println("Result: "+result);
			
			con.close();
			
		
		
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
		
	}

}
