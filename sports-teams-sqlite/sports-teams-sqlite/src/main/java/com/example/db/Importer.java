package com.example.db;

import com.example.model.Player;
import com.example.repo.PlayerRepo;
import com.example.repo.PositionRepo;
import com.example.repo.TeamRepo;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Importer {

    public static int importFile(
            Path file,
            TeamRepo teamRepo,
            PositionRepo positionRepo,
            PlayerRepo playerRepo
    ) throws Exception {

        CSVFormat fmt = CSVFormat.DEFAULT.builder()
                .setDelimiter(',')
                .setQuote('"')
                .setTrim(true)
                .build();

        int count = 0;

        try (Reader r = Files.newBufferedReader(file, StandardCharsets.UTF_8);
             CSVParser parser = new CSVParser(r, fmt)) {

            boolean first = true;
            for (CSVRecord rec : parser) {
                // первая строка — заголовок, пропускаем
                if (first) {
                    first = false;
                    continue;
                }

                // колонки строго по индексам:
                // 0 Name
                // 1 Team
                // 2 Position
                // 3 Height(inches)
                // 4 Weight(lbs)
                // 5 Age

                String name = rec.get(0).trim();
                String team = stripQuotesAndSpaces(rec.get(1));
                String position = stripQuotesAndSpaces(rec.get(2));

                int height = Integer.parseInt(rec.get(3).trim());
                int weight = Integer.parseInt(rec.get(4).trim());
                double age = Double.parseDouble(rec.get(5).trim());

                long teamId = teamRepo.getOrCreate(team);
                long posId = positionRepo.getOrCreate(position);

                Player p = new Player(0, name, teamId, posId, height, weight, age);
                playerRepo.insert(p);
                count++;
            }
        }

        return count;
    }

    private static String stripQuotesAndSpaces(String s) {
        if (s == null) return "";
        return s.replace("\"", "").trim();
    }
}
