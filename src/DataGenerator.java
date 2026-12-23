import java.util.Random;

public class DataGenerator {

    // Method ini bisa dipanggil oleh kelas Main/pengujian nanti
    public static int[] generateData(int jumlahData) {
        Random rand = new Random(42);
        int[] data = new int[jumlahData];
        int nilaiMinimum = 5000;
        int nilaiMaksimum = 20000000;

        for (int i = 0; i < jumlahData; i++) {
            data[i] = nilaiMinimum + rand.nextInt(nilaiMaksimum - nilaiMinimum + 1);
        }
        return data;
    }

    // Method untuk membagi data sesuai ukuran eksperimen (100, 1000, 5000, 10000)
    public static int[] ambilSebagianData(int[] dataUtama, int ukuran) {
        int[] hasil = new int[ukuran];
        for (int i = 0; i < ukuran; i++) {
            hasil[i] = dataUtama[i];
        }
        return hasil;
    }

    public static void main(String[] args) {
        // Studi Kasus 6 = Toko Online (Harga Produk Rp)
        int studiKasus = 6;
        int jumlahData = 10000;
        String namaKasus = "Toko Online";
        String atribut = "Harga Produk (Rp)";

        int[] data = generateData(jumlahData);

        System.out.println("STUDI KASUS: " + namaKasus + " (No. " + studiKasus + ")");
        System.out.println("Atribut: " + atribut);
        System.out.println("Jumlah data: " + jumlahData);

        System.out.println("\n20 data pertama:");
        for (int i = 0; i < 20; i++) {
            System.out.print(data[i] + " ");
        }

        int min = data[0];
        int max = data[0];
        for (int i = 1; i < jumlahData; i++) {
            if (data[i] < min) min = data[i];
            if (data[i] > max) max = data[i];
        }

        System.out.println("\n\nNilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);
    }
}