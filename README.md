# 📘 Pertemuan 11 – File Handling, Wrapper Class, dan Enum (Java)

Repository ini berisi kumpulan **latihan dan studi kasus Java** berdasarkan materi:

- Wrapper Class
- Enum Type
- File Reading & File Writing
- Studi Kasus OOP Sederhana

Project dibuat menggunakan **Java + Maven** dan ditujukan untuk **tugas perkuliahan Pemrograman Berorientasi Objek**.

---

👤 Author

Nama: Reyhan Fathir Alamsyah
NIM: 24552011032
Mata Kuliah: Pemrograman Berorientasi Objek

---

## 📂 Struktur Project

PERTEMUAN11
├─ src
│ └─ main
│ ├─ java
│ │ └─ com/example
│ │ ├─ Latihan1
│ │ │ └─ LatihanWrapperClass.java
│ │ ├─ Latihan2
│ │ │ ├─ LatihanEnumClass.java
│ │ │ └─ Level.java
│ │ ├─ Latihan3
│ │ │ └─ LatihanFileReading.java
│ │ ├─ Latihan4
│ │ │ └─ LatihanFileWriting.java
│ │ └─ Latihan5
│ │ ├─ Buku.java
│ │ ├─ Perpustakaan.java
│ │ └─ StatusBuku.java
│ └─ resources
│ └─ nilai_latihan3.txt
├─ buku.txt
├─ log.txt
├─ pom.xml
└─ README.md

---

## 🧪 Daftar Latihan

### ✅ Latihan 1 – Wrapper Class

**File:** `LatihanWrapperClass.java`

- Mengonversi `ArrayList<String>` menjadi `ArrayList<Integer>`
- Menggunakan `Integer.parseInt()`
- Studi penggunaan Wrapper Class dalam Collection

---

### ✅ Latihan 2 – Enum

**File:**

- `LatihanEnumClass.java`
- `Level.java`

- Membuat enum `Level` (`BEGINNER`, `INTERMEDIATE`, `EXPERT`)
- Setiap level memiliki poin minimum (0, 100, 500)
- Menggunakan constructor dan getter pada enum

---

### ✅ Latihan 3 – File Reading

**File:** `LatihanFileReading.java`  
**Resource:** `nilai_latihan3.txt`

- Membaca file nilai mahasiswa (format: `Nama,Nilai`)
- Menampilkan mahasiswa dengan nilai tertinggi
- Menggunakan `BufferedReader`
- Menggunakan `try-with-resources`

📌 **Catatan:**  
File input disimpan di `src/main/resources` dan dibaca menggunakan `ClassLoader`.

---

### ✅ Latihan 4 – File Writing

**File:** `LatihanFileWriting.java`  
**Output:** `log.txt`

- Menulis log aktivitas program ke file
- Format berisi waktu dan pesan
- Menggunakan `BufferedWriter`
- Menggunakan mode **append**

---

### ✅ Latihan 5 – Studi Kasus: Sistem Perpustakaan

**File:**

- `Buku.java`
- `StatusBuku.java`
- `Perpustakaan.java`

**Fitur:**

- Menyimpan data buku ke file (`buku.txt`)
- Membaca data buku dari file
- Mencari buku berdasarkan judul
- Menggunakan enum `StatusBuku` (`TERSEDIA`, `DIPINJAM`)
- Contoh buku menggunakan **novel sastra / literatur serius**

📖 Contoh buku:

- _White Night_ – Keigo Higashino
- _Norwegian Wood_ – Haruki Murakami
- _Kafka on the Shore_ – Haruki Murakami

---

## ▶️ Daftar file main() Setiap Latihan

1. Latihan 1 - LatihanWrapperClass.java
2. Latihan 2 - LatihanEnumClass.java
3. Latihan 3 - LatihanFileReading.java
4. Latihan 4 - LatihanFileWriting.java
5. Latihan 5 - Perpustakaan.java
