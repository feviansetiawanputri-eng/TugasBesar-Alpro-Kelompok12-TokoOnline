public class BubbleSort {
    public static long jumlahPerbandingan = 0;

    public static void bubbleSortAscending(int[] arr) {
        jumlahPerbandingan = 0;
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                jumlahPerbandingan++; // hitung setiap perbandingan dua elemen
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}