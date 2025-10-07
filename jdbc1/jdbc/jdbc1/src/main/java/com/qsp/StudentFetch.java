package com.qsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class StudentFetch {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			Class.forName("org.postgresql.Driver");
			Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/qsp","postgres","root");
			Statement stm=con.createStatement();
			stm.addBatch("insert into student values(1,'xyz')");
			stm.addBatch("insert into student values(2,'abc')");
			stm.addBatch("update student set name='xyz123' where id=1");
			stm.addBatch("delete from student where id=2");
			stm.executeBatch();
			System.out.println("batch executed");
			con.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
