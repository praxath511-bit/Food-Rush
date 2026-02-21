package com.tap.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DOA_connection {

    private static final String URL = "jdbc:mysql://localhost:3306/foodrush";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
//            System.out.println("DB Connected Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
