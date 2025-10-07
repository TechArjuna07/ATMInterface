package com.qsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class DynamicQuery {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			Connection con = DriverManager
					.getConnection("jdbc:postgresql://localhost:5432/qsp?user=postgres&password=root");
			// 3rd step
			PreparedStatement pstm = con.prepareStatement("update student set name=? where id=?");
			pstm.setString(1, "Bhushan");
			pstm.setInt(2, 111);
			//4th
			pstm.executeUpdate();
			System.out.println("updated");
			// 5th step
			con.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
