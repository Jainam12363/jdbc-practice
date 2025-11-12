package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectTest {

	public static void main(String[] args) {

		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","Jainam","audir8vk2003");
			String query="select * from student";
			Statement stm=con.createStatement();
			
			ResultSet rs = stm.executeQuery(query);
			
			while(rs.next()){ //next() checks whether data is present on each line or not
				int rollno = rs.getInt(1); //to get data we use getInt and since roll no is in first column we use 1.
				System.out.println(rollno);
				String name= rs.getString(2);
				System.out.println(name);
			}
			
			con.close();
			
		}
		catch(ClassNotFoundException e){
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
