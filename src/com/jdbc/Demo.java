package com.jdbc;

import java.sql.*;

public class Demo {
	
	public static void main(String [] args) {
		
		// Data base url
		String url = "jdbc:mysql://localhost:3306/my_db";
	
		// The name of the MySQL account
		String userName = "root";
				
		// The password of the MySQL account
		String userPassword = "toor";
	
		// Update query
		String query = "INSERT into user (Id, Name, Country ) VALUES (1, 'Zigmund', 'DE')";
	
		// Update query1	
		String query1 = "INSERT into user (Id, Name, Country ) VALUES (2, 'Julia', 'USA')";
		
		// Update query2
		String query2 = "INSERT into user (Id, Name, Country ) VALUES (3, 'Elke', 'DE')";
	
		// Establish JDBC connection
		try {
		
			// Loading 8.2.0 Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
		
			// Establishing connection
			Connection con = DriverManager.getConnection(url, userName, userPassword);
		
			// Creating statement
			Statement st = con.createStatement();
		
			// Execute query, query1, query2
			int number_of_rows_updated = st.executeUpdate(query);
			number_of_rows_updated += st.executeUpdate(query1);
			number_of_rows_updated += st.executeUpdate(query2);
		
			System.out.println("Number of rows updated in DB: " + number_of_rows_updated);
		
			// Close the connection
			st.close();
			con.close();
		
			System.out.println("Connection closed.");
		
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
	}
}
