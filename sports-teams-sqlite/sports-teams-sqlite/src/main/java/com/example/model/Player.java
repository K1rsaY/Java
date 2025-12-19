package com.example.model;

public record Player(
        long id,
        String name,
        long teamId,
        long positionId,
        int heightInches,
        int weightLbs,
        double age
) {}
