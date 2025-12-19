package com.example.db;

import java.sql.Connection;
import java.sql.Statement;

public class Schema {

    public static void createTables(Connection conn) throws Exception {
        try (Statement st = conn.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON;");

            st.execute("""
                CREATE TABLE IF NOT EXISTS team (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  code TEXT NOT NULL UNIQUE
                );
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS position (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  name TEXT NOT NULL UNIQUE
                );
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS player (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  name TEXT NOT NULL,
                  team_id INTEGER NOT NULL,
                  position_id INTEGER NOT NULL,
                  height_in INTEGER NOT NULL,
                  weight_lb INTEGER NOT NULL,
                  age REAL NOT NULL,
                  FOREIGN KEY(team_id) REFERENCES team(id),
                  FOREIGN KEY(position_id) REFERENCES position(id)
                );
            """);

            st.execute("CREATE INDEX IF NOT EXISTS idx_player_team ON player(team_id);");
            st.execute("CREATE INDEX IF NOT EXISTS idx_player_position ON player(position_id);");
        }
    }
}
