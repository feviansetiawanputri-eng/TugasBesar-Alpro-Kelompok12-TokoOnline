public class InterpolationSearch {
    public static long jumlahPerbandingan = 0;

    // Prasyarat: data harus sudah terurut ascending
    public static int interpolationSearch(int[] data, int target) {
        jumlahPerbandingan = 0;
        int low = 0;
        int high = data.length - 1;

        while (low <= high && target >= data[low] && target <= data[high]) {
            if (low == high || data[high] == data[low]) {
                jumlahPerbandingan++;
                if (data[low] == target) {
                    return low;
                }
                return -1;
            }

            // Gunakan long pada perkalian agar tidak overflow pada harga jutaan (sampai 20.000.000)
            int pos = low + (int) (((long) (target - data[low]) * (high - low)) / (data[high] - data[low]));
            jumlahPerbandingan++; // hitung setiap pemeriksaan terhadap target

            if (data[pos] == target) {
                return pos;
            } else if (data[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        return -1; // tidak ditemukan
    }
}