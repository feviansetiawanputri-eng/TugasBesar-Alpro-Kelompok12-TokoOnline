# Tugas Besar Algoritma dan Pemrograman — Kelompok 12
## Studi Kasus: Toko Online (Harga Produk)

Proyek ini merupakan implementasi dan analisis perbandingan dua algoritma **Sorting** dan dua algoritma **Searching** menggunakan bahasa pemrograman **Java** pada struktur data array satu dimensi (`int[]`).

### Anggota Kelompok
- **Siti Miftahul Farihah** — *(202510370110222)*
- **Fevian Setiawan Putri** — *(202510370110254)*
- **R A. Djasmin irdina Dzikra Maharani** — *(202510370110256)*

### Deskripsi Studi Kasus & Data
- **Studi Kasus:** Toko Online
- **Atribut Numerik:** Harga Produk (Rp) dengan rentang `5.000` – `20.000.000`
- **Jumlah Data Utama:** `10.000` elemen (`new Random(42)` agar data dapat direproduksi)
- **Variasi Ukuran Uji:** `100`, `1.000`, `5.000`, dan `10.000`

### Algoritma yang Diimplementasikan
1. **Sorting (Pengurutan Ascending):**
    - Bubble Sort (dengan optimasi *early-exit* / *swap flag*)
    - Shell Sort
2. **Searching (Data Terurut Ascending):**
    - Fibonacci Search
    - Interpolation Search

### Struktur Proyek (`src/`)
- `DataGenerator.java` — Membangkitkan data harga produk acak dan membagi dataset sesuai ukuran uji.
- `BubbleSort.java` — Implementasi algoritma Bubble Sort.
- `ShellSort.java` — Implementasi algoritma Shell Sort.
- `FibonacciSearch.java` — Implementasi algoritma Fibonacci Search.
- `InterpolationSearch.java` — Implementasi algoritma Interpolation Search.
- `Main.java` — Menjalankan seluruh skenario eksperimen (5 pengulangan per skenario) dan menampilkan hasil rata-rata waktu eksekusi (`System.nanoTime()`) serta jumlah perbandingan.

### Cara Menjalankan Program
1. Clone atau buka repository ini di **IntelliJ IDEA** (JDK 25).
2. Buka file `src/Main.java`.
3. Klik tombol **Run (▶)** atau tekan `Shift + F10`.

Atau melalui terminal:
```bash
cd src
javac *.java
java Main