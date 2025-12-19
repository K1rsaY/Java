package com.example.repo;

import com.example.model.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PlayerRepo {
    private final Connection conn;

    public PlayerRepo(Connection conn) {
        this.conn = conn;
    }

    public void insert(Player p) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement("""
            INSERT INTO player(name, team_id, position_id, height_in, weight_lb, age)
            VALUES(?,?,?,?,?,?)
        """)) {
            ps.setString(1, p.name());
            ps.setLong(2, p.teamId());
            ps.setLong(3, p.positionId());
            ps.setInt(4, p.heightInches());
            ps.setInt(5, p.weightLbs());
            ps.setDouble(6, p.age());
            ps.executeUpdate();
        }
    }
}
