package com.qsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentInsert {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	try {
		Class.forName("org.postgresql.Driver");
		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/qsp","postgres","root");
		PreparedStatement ps=con.prepareStatement("insert into student values(?,?)");
		System.out.println("enter id");
		ps.setInt(1, sc.nextInt());
		System.out.println("enter name");
		ps.setString(2, sc.next());
		ps.execute();
		System.out.println("inserted");
		con.close();
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
