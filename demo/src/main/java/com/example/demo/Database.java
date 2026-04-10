package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    public static Connection connect() throws SQLException {
        String url = "jdbc:sqlite:C:/Users/polan/IdeaProjects/demo/users.db";
        return DriverManager.getConnection(url);
    }
}