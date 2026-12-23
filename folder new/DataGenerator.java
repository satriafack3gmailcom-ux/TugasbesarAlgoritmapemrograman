import java.util.Random;

/**
 * Generator dataset untuk studi kasus Reservasi Hotel.
 * Atribut numerik: Total Harga (Rp) dengan rentang 200.000 - 5.000.000.
 * Menggunakan seed Random(42) agar hasil eksperimen dapat direproduksi.
 */
public class DataGenerator {
    public static final int JUMLAH_DATA_UTAMA = 10000;
    public static final int NILAI_MINIMUM = 200000;
    public static final int NILAI_MAKSIMUM = 5000000;
    public static final long SEED = 42L;

    public static int[] generateReservasiHotel() {
        Random rand = new Random(SEED);
        int[] data = new int[JUMLAH_DATA_UTAMA];
        for (int i = 0; i < JUMLAH_DATA_UTAMA; i++) {
            data[i] = NILAI_MINIMUM + rand.nextInt(NILAI_MAKSIMUM - NILAI_MINIMUM + 1);
        }
        return data;
    }

    public static int[] slicePrefix(int[] source, int size) {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = source[i];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] data = generateReservasiHotel();
        int min = data[0];
        int max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] < min) min = data[i];
            if (data[i] > max) max = data[i];
        }

        System.out.println("STUDI KASUS: Reservasi Hotel");
        System.out.println("Atribut: Total Harga (Rp)");
        System.out.println("Jumlah data: " + data.length);
        System.out.println("\n20 data pertama:");
        for (int i = 0; i < 20; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println("\n\nNilai minimum: Rp " + min);
        System.out.println("Nilai maksimum: Rp " + max);
    }
}

