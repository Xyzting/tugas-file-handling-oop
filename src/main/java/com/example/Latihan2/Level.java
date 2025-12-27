package com.example.Latihan2;

public enum Level {
    BEGINNER(0),
    INTERMEDIATE(100),
    EXPERT(500);

    private final int minPoint;

    Level(int minPoint) {
        this.minPoint = minPoint;
    }

    public int getMinPoint() {
        return minPoint;
    }
}
