package com.example.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class Queries {

    public record TeamAvg(String teamCode, double avgAge) {}
    public record PlayerRow(String name, int height, int weight, double age) {}

    // Задача 1: средний возраст по всем командам
    public static List<TeamAvg> avgAgeByTeam(Connection conn) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement("""
            SELECT t.code AS team, AVG(p.age) AS avg_age
            FROM player p
            JOIN team t ON t.id = p.team_id
            GROUP BY t.code
            ORDER BY t.code;
        """)) {
            try (ResultSet rs = ps.executeQuery()) {
                List<TeamAvg> out = new ArrayList<>();
                while (rs.next()) out.add(new TeamAvg(rs.getString("team"), rs.getDouble("avg_age")));
                return out;
            }
        }
    }

    // Задача 2: команда с самым высоким средним ростом
    public static String teamWithMaxAvgHeight(Connection conn) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement("""
            SELECT t.code AS team, AVG(p.height_in) AS avg_h
            FROM player p
            JOIN team t ON t.id = p.team_id
            GROUP BY t.code
            ORDER BY avg_h DESC
            LIMIT 1;
        """)) {
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return rs.getString("team");
            }
        }
    }

    // 5 самых высоких игроков команды
    public static List<PlayerRow> top5TallestInTeam(Connection conn, String teamCode) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement("""
            SELECT p.name, p.height_in, p.weight_lb, p.age
            FROM player p
            JOIN team t ON t.id = p.team_id
            WHERE t.code = ?
            ORDER BY p.height_in DESC, p.weight_lb DESC, p.age DESC
            LIMIT 5;
        """)) {
            ps.setString(1, teamCode);
            try (ResultSet rs = ps.executeQuery()) {
                List<PlayerRow> out = new ArrayList<>();
                while (rs.next()) {
                    out.add(new PlayerRow(
                            rs.getString("name"),
                            rs.getInt("height_in"),
                            rs.getInt("weight_lb"),
                            rs.getDouble("age")
                    ));
                }
                return out;
            }
        }
    }

    // Задача 3: команды с avg рост 74..78 и avg вес 190..210; выбрать с самым высоким avg возрастом
    public static Optional<TeamAvg> bestTeamByConstraints(Connection conn) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement("""
            SELECT t.code AS team, AVG(p.age) AS avg_age
            FROM player p
            JOIN team t ON t.id = p.team_id
            GROUP BY t.code
            HAVING AVG(p.height_in) BETWEEN 74 AND 78
               AND AVG(p.weight_lb) BETWEEN 190 AND 210
            ORDER BY avg_age DESC
            LIMIT 1;
        """)) {
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(new TeamAvg(rs.getString("team"), rs.getDouble("avg_age")));
            }
        }
    }
}
