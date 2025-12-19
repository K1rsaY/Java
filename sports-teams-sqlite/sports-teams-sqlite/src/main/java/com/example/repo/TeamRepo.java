package com.example.repo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TeamRepo {
    private final Connection conn;

    public TeamRepo(Connection conn) {
        this.conn = conn;
    }

    public long getOrCreate(String code) throws Exception {
        String clean = code.trim();
        try (PreparedStatement ps = conn.prepareStatement("SELECT id FROM team WHERE code=?")) {
            ps.setString(1, clean);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getLong(1);
            }
        }

        try (PreparedStatement ps = conn.prepareStatement("INSERT INTO team(code) VALUES(?)")) {
            ps.setString(1, clean);
            ps.executeUpdate();
        }

        try (PreparedStatement ps = conn.prepareStatement("SELECT id FROM team WHERE code=?")) {
            ps.setString(1, clean);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getLong(1);
            }
        }
    }
}
