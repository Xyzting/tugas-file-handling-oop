package com.example.Latihan3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LatihanFileReading {

    public static void main(String[] args) {

        String namaTertinggi = "";
        int nilaiTertinggi = Integer.MIN_VALUE;

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                LatihanFileReading.class
                        .getClassLoader()
                        .getResourceAsStream("nilai_latihan3.txt")
        ))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                String[] data = baris.split(",");
                String nama = data[0];
                int nilai = Integer.parseInt(data[1]);

                if (nilai > nilaiTertinggi) {
                    nilaiTertinggi = nilai;
                    namaTertinggi = nama;
                }
            }

            System.out.println("Mahasiswa nilai tertinggi:");
            System.out.println(namaTertinggi + " (" + nilaiTertinggi + ")");

        } catch (IOException e) {
            System.out.println("Error membaca file: " + e.getMessage());
        }

    }
}
