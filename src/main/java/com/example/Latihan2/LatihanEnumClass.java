package com.example.Latihan2;

public class LatihanEnumClass {

    public static void main(String[] args) {
        Level level = Level.EXPERT;

        System.out.println("Level: " + level);
        System.out.println("Minimal poin: " + level.getMinPoint());
    }
}
