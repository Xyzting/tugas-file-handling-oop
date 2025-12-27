package com.example.Latihan1;

import java.util.ArrayList;

public class LatihanWrapperClass {

    public static void main(String[] args) {

        ArrayList<String> dataString = new ArrayList<>();
        dataString.add("10");
        dataString.add("20");
        dataString.add("30");

        ArrayList<Integer> dataInteger = new ArrayList<>();

        for (String s : dataString) {
            // Wrapper class Integer
            Integer angka = Integer.valueOf(s);
            dataInteger.add(angka);
        }

        System.out.println("Data Integer: " + dataInteger);
    }
}
