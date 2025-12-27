package com.example.Latihan4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

public class LatihanFileWriting {

    public static void main(String[] args) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("log.txt", true))) {

            writer.write("Log: Program dijalankan - " + new Date());
            writer.newLine();

            System.out.println("Log berhasil ditulis!");

        } catch (IOException e) {
            System.out.println("Error menulis log: " + e.getMessage());
        }
    }
}
