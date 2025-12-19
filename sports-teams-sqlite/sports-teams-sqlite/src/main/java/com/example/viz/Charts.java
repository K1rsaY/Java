package com.example.viz;

import com.example.service.Queries.TeamAvg;
import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Charts {

    public static Path avgAgeChart(List<TeamAvg> data, Path outputDir) throws Exception {
        Files.createDirectories(outputDir);

        var teams = data.stream().map(TeamAvg::teamCode).toList();
        var ages = data.stream().map(TeamAvg::avgAge).toList();

        CategoryChart chart = new CategoryChartBuilder()
                .width(1200).height(700)
                .title("Средний возраст по командам")
                .xAxisTitle("Команда")
                .yAxisTitle("Средний возраст")
                .build();

        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNE);
        chart.getStyler().setXAxisLabelRotation(90);

        chart.addSeries("avg(age)", teams, ages);

        Path out = outputDir.resolve("avg_age_by_team.png");
        BitmapEncoder.saveBitmap(chart, out.toString(), BitmapEncoder.BitmapFormat.PNG);
        return out;
    }
}
