public class ShellSort {
    public static long jumlahPerbandingan = 0;

    public static void shellSortAscending(int[] arr) {
        jumlahPerbandingan = 0;
        int n = arr.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;

                while (j >= gap) {
                    jumlahPerbandingan++; // hitung setiap perbandingan
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                        j -= gap;
                    } else {
                        break;
                    }
                }
                arr[j] = temp;
            }
        }
    }
}