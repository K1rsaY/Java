package com.example;

import com.example.db.Database;
import com.example.db.Importer;
import com.example.db.Schema;
import com.example.repo.PlayerRepo;
import com.example.repo.PositionRepo;
import com.example.repo.TeamRepo;
import com.example.service.Queries;
import com.example.viz.Charts;

import java.nio.file.Path;
import java.sql.Connection;

public class Main {

    public static void main(String[] args) {
        Path dataFile = Path.of("data", "sports-teams.csv");
        Path dbFile = Path.of("sports.db");
        Path outputDir = Path.of("output");

        try {
            Database db = new Database(dbFile.toString());

            try (Connection conn = db.connect()) {
                conn.setAutoCommit(false);

                Schema.createTables(conn);

                conn.createStatement().execute("DELETE FROM player;");
                conn.createStatement().execute("DELETE FROM team;");
                conn.createStatement().execute("DELETE FROM position;");

                TeamRepo teamRepo = new TeamRepo(conn);
                PositionRepo positionRepo = new PositionRepo(conn);
                PlayerRepo playerRepo = new PlayerRepo(conn);

                int imported = Importer.importFile(dataFile, teamRepo, positionRepo, playerRepo);
                conn.commit();

                System.out.println("Импорт завершён. Строк загружено: " + imported);
            }

            // Запросы + визуализация
            try (Connection conn = db.connect()) {

                System.out.println("\nЗадача 1: средний возраст по всем командам");
                var avgAge = Queries.avgAgeByTeam(conn);
                for (var row : avgAge) {
                    System.out.printf("%s -> %.2f%n", row.teamCode(), row.avgAge());
                }

                var chartPath = Charts.avgAgeChart(avgAge, outputDir);
                System.out.println("Диаграмма сохранена: " + chartPath.toAbsolutePath());

                System.out.println("\nЗадача 2: команда с самым высоким средним ростом");
                String bestByHeight = Queries.teamWithMaxAvgHeight(conn);
                System.out.println("Команда: " + bestByHeight);

                System.out.println("Топ-5 самых высоких игроков команды " + bestByHeight + ":");
                var top5 = Queries.top5TallestInTeam(conn, bestByHeight);
                for (var p : top5) {
                    System.out.printf(" - %s | height=%din | weight=%dlb | age=%.2f%n",
                            p.name(), p.height(), p.weight(), p.age());
                }

                System.out.println("\nЗадача 3: ограничения по avg росту/весу + максимум avg возраста");
                var opt = Queries.bestTeamByConstraints(conn);
                if (opt.isPresent()) {
                    var row = opt.get();
                    System.out.printf("Команда: %s | средний возраст=%.2f%n", row.teamCode(), row.avgAge());
                } else {
                    System.out.println("Команд, удовлетворяющих условиям, не найдено.");
                }
            }

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
