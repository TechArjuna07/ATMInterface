package com.qsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCSteps { 

    public static void main(String[] args) {
        try {     
            // 1st step
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver class is loaded");
            
            // 2nd step
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/qsp?user=postgres&password=root");
            System.out.println("Connection is created");
            
            // 3rd step
            Statement stm = con.createStatement();
            System.out.println("Statement is created");
            
            // 4th step
         ResultSet rs=stm.executeQuery("select * from student");
        		 while(rs.next())
        		 {
        			 System.out.println(rs.getInt("id"));
        			 System.out.println(rs.getString("name"));
        		 }
            // 5th step
            con.close();
            System.out.println("Connection is closed");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}