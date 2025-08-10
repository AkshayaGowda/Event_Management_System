/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.event_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;

import java.util.Properties;

public class conn {
    // init database constants
    private static final String DATABASE_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/crud";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";
    private static final String MAX_POOL = "250";

    static PreparedStatement prepareStatement(String query) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // init connection object
    private Connection connection;
//    // init properties object
//    private Properties properties;
     Statement s;
     
     
     public conn(){
         try {
                Class.forName(DATABASE_DRIVER);
                connection = DriverManager.getConnection(DATABASE_URL, USERNAME,PASSWORD);
                s = connection.createStatement();
                System.out.println("DataBase Connected");
//               String q = "select * from user where name='"+admin+"' and password='"+12345+"'";
//               
////            
//            ResultSet rs = s.executeQuery(q);
//            System.out.print(rs);
            System.out.println("Database Connected");
          } catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
            }
     }
     public static void main(String args[]){
         conn c = new conn();
     }
}