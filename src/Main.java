import java.util.Arrays;

public class Main {

    // Helper: membuat salinan array agar data asli tidak berubah
    public static int[] salinArray(int[] sumber) {
        return Arrays.copyOf(sumber, sumber.length);
    }

    // Helper: membalik array ascending menjadi descending
    public static int[] balikArray(int[] ascending) {
        int[] desc = new int[ascending.length];
        for (int i = 0; i < ascending.length; i++) {
            desc[i] = ascending[ascending.length - 1 - i];
        }
        return desc;
    }

    // Menampilkan sebagian data (10 awal) sesuai ketentuan data besar
    public static void tampilkanSebagian(int[] arr, String label) {
        System.out.print(label + " [10 data pertama]: ");
        int batas = Math.min(10, arr.length);
        for (int i = 0; i < batas; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("...");
    }

    public static void main(String[] args) {
        int[] dataUtama = DataGenerator.generateData(10000);
        int[] ukuranData = {100, 1000, 5000, 10000};
        int pengulangan = 5;

        System.out.println("==========================================================================");
        System.out.println("EKSPERIMEN SORTING - STUDI KASUS TOKO ONLINE (HARGA PRODUK)");
        System.out.println("==========================================================================");
        System.out.printf("%-15s | %-8s | %-12s | %-20s | %-15s%n",
                "Algoritma", "Ukuran", "Kondisi", "Rata-rata Waktu (ns)", "Perbandingan");
        System.out.println("--------------------------------------------------------------------------");

        for (int ukuran : ukuranData) {
            int[] randomData = DataGenerator.ambilSebagianData(dataUtama, ukuran);

            // Siapkan data Ascending & Descending dari data Random
            int[] ascendingData = salinArray(randomData);
            ShellSort.shellSortAscending(ascendingData);
            int[] descendingData = balikArray(ascendingData);

            // Tampilkan contoh sebelum & sesudah khusus ukuran 100
            if (ukuran == 100) {
                tampilkanSebagian(randomData, "Contoh data ukuran 100 (Sebelum Sorting)");
                tampilkanSebagian(ascendingData, "Contoh data ukuran 100 (Sesudah Sorting)");
                System.out.println("--------------------------------------------------------------------------");
            }

            String[] kondisiList = {"Random", "Ascending", "Descending"};
            int[][] datasetKondisi = {randomData, ascendingData, descendingData};

            for (int k = 0; k < kondisiList.length; k++) {
                String kondisi = kondisiList[k];
                int[] dataAsli = datasetKondisi[k];

                // Uji Bubble Sort
                long totalWaktuBubble = 0;
                long perbandinganBubble = 0;
                for (int r = 0; r < pengulangan; r++) {
                    int[] arrUji = salinArray(dataAsli);
                    long start = System.nanoTime();
                    BubbleSort.bubbleSortAscending(arrUji);
                    long end = System.nanoTime();
                    totalWaktuBubble += (end - start);
                    perbandinganBubble = BubbleSort.jumlahPerbandingan;
                }
                long rataWaktuBubble = totalWaktuBubble / pengulangan;
                System.out.printf("%-15s | %-8d | %-12s | %-20d | %-15d%n",
                        "Bubble Sort", ukuran, kondisi, rataWaktuBubble, perbandinganBubble);

                // Uji Shell Sort
                long totalWaktuShell = 0;
                long perbandinganShell = 0;
                for (int r = 0; r < pengulangan; r++) {
                    int[] arrUji = salinArray(dataAsli);
                    long start = System.nanoTime();
                    ShellSort.shellSortAscending(arrUji);
                    long end = System.nanoTime();
                    totalWaktuShell += (end - start);
                    perbandinganShell = ShellSort.jumlahPerbandingan;
                }
                long rataWaktuShell = totalWaktuShell / pengulangan;
                System.out.printf("%-15s | %-8d | %-12s | %-20d | %-15d%n",
                        "Shell Sort", ukuran, kondisi, rataWaktuShell, perbandinganShell);
            }
        }

        System.out.println("\n==========================================================================");
        System.out.println("EKSPERIMEN SEARCHING - DATA TERURUT ASCENDING");
        System.out.println("==========================================================================");
        System.out.printf("%-22s | %-8s | %-18s | %-20s | %-15s%n",
                "Algoritma", "Ukuran", "Posisi Target", "Rata-rata Waktu (ns)", "Perbandingan");
        System.out.println("--------------------------------------------------------------------------");

        for (int ukuran : ukuranData) {
            int[] dataTerurut = DataGenerator.ambilSebagianData(dataUtama, ukuran);
            ShellSort.shellSortAscending(dataTerurut);

            int targetAwal = dataTerurut[0];
            int targetTengah = dataTerurut[ukuran / 2];
            int targetAkhir = dataTerurut[ukuran - 1];
            int targetTidakAda = 1; // Di bawah rentang minimum (5.000), pasti tidak ditemukan

            String[] namaTarget = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};
            int[] nilaiTarget = {targetAwal, targetTengah, targetAkhir, targetTidakAda};

            for (int t = 0; t < namaTarget.length; t++) {
                String posisi = namaTarget[t];
                int target = nilaiTarget[t];

                // Uji Fibonacci Search
                long totalWaktuFib = 0;
                long perbandinganFib = 0;
                for (int r = 0; r < pengulangan; r++) {
                    long start = System.nanoTime();
                    FibonacciSearch.fibonacciSearch(dataTerurut, target);
                    long end = System.nanoTime();
                    totalWaktuFib += (end - start);
                    perbandinganFib = FibonacciSearch.jumlahPerbandingan;
                }
                long rataWaktuFib = totalWaktuFib / pengulangan;
                System.out.printf("%-22s | %-8d | %-18s | %-20d | %-15d%n",
                        "Fibonacci Search", ukuran, posisi, rataWaktuFib, perbandinganFib);

                // Uji Interpolation Search
                long totalWaktuInterp = 0;
                long perbandinganInterp = 0;
                for (int r = 0; r < pengulangan; r++) {
                    long start = System.nanoTime();
                    InterpolationSearch.interpolationSearch(dataTerurut, target);
                    long end = System.nanoTime();
                    totalWaktuInterp += (end - start);
                    perbandinganInterp = InterpolationSearch.jumlahPerbandingan;
                }
                long rataWaktuInterp = totalWaktuInterp / pengulangan;
                System.out.printf("%-22s | %-8d | %-18s | %-20d | %-15d%n",
                        "Interpolation Search", ukuran, posisi, rataWaktuInterp, perbandinganInterp);
            }
        }
        System.out.println("==========================================================================");
    }
}