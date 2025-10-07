package com.qsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class EmployeeUpdate {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/qsp?user=postgres&password=root");
			Statement stm = con.createStatement();
			stm.execute("update employee set phone=999 where id=101");
			System.out.println("updated");
			con.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO: handle exception
		}
	
	}
}
