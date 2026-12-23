# Tugas Besar Algoritma dan Pemrograman — Reservasi Hotel

**Kelompok:** 11  
**Nama:** Muhammad Satria Mukti Wibawa  
**NIM:** 202510370110009  
**Kelas:** E  
**Studi Kasus:** Reservasi Hotel (Atribut: Total Harga dalam Rp, rentang `200.000 – 5.000.000`)  
**Algoritma Sorting:** Bubble Sort (dengan *early-exit flag*) & Selection Sort  
**Algoritma Searching:** Binary Search & Interpolation Search

## Struktur Berkas
- `DataGenerator.java` — Pembangkit 10.000 data acak menggunakan `Random(42)`.
- `SortingAlgorithms.java` — Implementasi Bubble Sort & Selection Sort (ascending) dengan penghitung perbandingan & pertukaran.
- `SearchingAlgorithms.java` — Implementasi Binary Search & Interpolation Search dengan penghitung perbandingan.
- `MainExperiment.java` — Program utama untuk menjalankan seluruh skenario eksperimen (`n = 100, 1.000, 5.000, 10.000`), menghitung rata-rata 5 pengulangan `System.nanoTime()`, dan mengekspor `hasil_sorting.csv` serta `hasil_searching.csv`.
- `hasil_sorting.csv` & `hasil_searching.csv` — Keluaran data hasil eksperimen.

## Cara Menjalankan
javac DataGenerator.java SortingAlgorithms.java SearchingAlgorithms.java MainExperiment.java
java MainExperiment

Untuk mencoba mode pencarian interaktif (cocok saat demonstrasi):
java MainExperiment --interactive
