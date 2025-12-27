package com.example.Latihan5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Perpustakaan {

    static String FILE = "buku.txt";

    public static void simpanBuku(Buku buku) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE, true))) {

            writer.write(buku.toCSV());
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error simpan buku");
        }
    }

    public static ArrayList<Buku> bacaBuku() {
        ArrayList<Buku> daftar = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(FILE))) {

            String baris;
            while ((baris = reader.readLine()) != null) {
                daftar.add(Buku.fromCSV(baris));
            }

        } catch (IOException e) {
            System.out.println("File belum ada");
        }

        return daftar;
    }

    public static void cariBuku(String judulCari) {
        for (Buku b : bacaBuku()) {
            if (b.getJudul().equalsIgnoreCase(judulCari)) {
                System.out.println("Buku ditemukan:");
                System.out.println(b);
                return;
            }
        }
        System.out.println("Buku tidak ditemukan");
    }

    public static void main(String[] args) {
        simpanBuku(new Buku("White Night", "Keigo Higashino", 1999, StatusBuku.TERSEDIA));
        simpanBuku(new Buku("The Devotion of Suspect X", "Keigo Higashino", 2005, StatusBuku.DIPINJAM));
        simpanBuku(new Buku("Norwegian Wood", "Haruki Murakami", 1987, StatusBuku.TERSEDIA));
        simpanBuku(new Buku("Kafka on the Shore", "Haruki Murakami", 2002, StatusBuku.DIPINJAM));
        simpanBuku(new Buku("The Silent Cry", "Kenzaburo Oe", 1967, StatusBuku.TERSEDIA));

        cariBuku("Kafka on the Shore");
    }
}
