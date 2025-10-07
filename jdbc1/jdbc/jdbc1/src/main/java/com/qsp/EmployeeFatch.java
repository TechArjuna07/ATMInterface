package com.qsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class EmployeeFatch {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/qsp?user=postgres&password=root");
			Statement stm = con.createStatement();
			stm.executeQuery("select * from employee");
			con.close();
			System.out.println("deleted");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO: handle exception
		}
	
	}
}
