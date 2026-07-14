package com.food.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	public static final String URL ="jdbc:mysql://localhost:3306/food_delivery_application";
	public static final String USER="root";
	public static final String PASSWORD="Ranga@1440";
//	public static final Connection con = null;
	
	
	public static Connection getConnection(){
		
		try
		{
//			Class.forName("com.jdbc.cj.")
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection con=DriverManager.getConnection(URL, USER, PASSWORD);
			

			return con;
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
		
		
		
	}
	
	
	
	
	

}
