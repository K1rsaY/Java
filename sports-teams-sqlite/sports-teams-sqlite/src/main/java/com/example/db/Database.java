package com.example.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private final String url;

    public Database(String dbFilePath) {
        this.url = "jdbc:sqlite:" + dbFilePath;
    }

    public Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }
}
