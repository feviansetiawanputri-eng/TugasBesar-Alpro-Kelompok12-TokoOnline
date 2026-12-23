public class FibonacciSearch {
    public static long jumlahPerbandingan = 0;

    // Prasyarat: data harus sudah terurut ascending
    public static int fibonacciSearch(int[] arr, int target) {
        jumlahPerbandingan = 0;
        int n = arr.length;

        int fib2 = 0;
        int fib1 = 1;
        int fib = fib2 + fib1;

        while (fib < n) {
            fib2 = fib1;
            fib1 = fib;
            fib = fib2 + fib1;
        }

        int offset = -1;

        while (fib > 1) {
            int i = Math.min(offset + fib2, n - 1);
            jumlahPerbandingan++; // hitung setiap pemeriksaan terhadap target

            if (arr[i] < target) {
                fib = fib1;
                fib1 = fib2;
                fib2 = fib - fib1;
                offset = i;
            } else if (arr[i] > target) {
                fib = fib2;
                fib1 = fib1 - fib2;
                fib2 = fib - fib1;
            } else {
                return i; // ditemukan
            }
        }

        if (fib1 == 1 && offset + 1 < n) {
            jumlahPerbandingan++;
            if (arr[offset + 1] == target) {
                return offset + 1;
            }
        }

        return -1; // tidak ditemukan
    }
}