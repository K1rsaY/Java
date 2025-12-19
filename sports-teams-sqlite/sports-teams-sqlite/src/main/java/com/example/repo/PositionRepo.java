package com.example.repo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PositionRepo {
    private final Connection conn;

    public PositionRepo(Connection conn) {
        this.conn = conn;
    }

    public long getOrCreate(String name) throws Exception {
        String clean = name.trim();
        try (PreparedStatement ps = conn.prepareStatement("SELECT id FROM position WHERE name=?")) {
            ps.setString(1, clean);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getLong(1);
            }
        }

        try (PreparedStatement ps = conn.prepareStatement("INSERT INTO position(name) VALUES(?)")) {
            ps.setString(1, clean);
            ps.executeUpdate();
        }

        try (PreparedStatement ps = conn.prepareStatement("SELECT id FROM position WHERE name=?")) {
            ps.setString(1, clean);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getLong(1);
            }
        }
    }
}
