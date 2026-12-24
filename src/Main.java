import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Program utama eksperimen Tugas Besar Algoritma dan Pemrograman.
 * Nama Muhammad Satria Mukti W | Kelompok 11 | Kelas E | Studi Kasus: Reservasi Hotel (Total Harga, Rp)
 * Sorting: Bubble Sort & Selection Sort
 * Searching: Binary Search & Interpolation Search
 */
public class Main {
    private static final int[] SIZES = {100, 1000, 5000, 10000};
    private static final int WARMUP_RUNS = 2;
    private static final int REPEATS = 5;

    private static int findMissingTargetInsideRange(int[] sorted) {
        for (int i = sorted.length / 2; i < sorted.length - 1; i++) {
            if (sorted[i + 1] - sorted[i] >= 2) {
                return sorted[i] + 1;
            }
        }
        for (int i = 0; i < sorted.length - 1; i++) {
            if (sorted[i + 1] - sorted[i] >= 2) {
                return sorted[i] + 1;
            }
        }
        return sorted[sorted.length - 1] + 1;
    }

    private static void printSample(String label, int[] arr, int count) {
        System.out.print(label + ": ");
        int limit = Math.min(count, arr.length);
        for (int i = 0; i < limit; i++) {
            System.out.print(arr[i] + (i < limit - 1 ? ", " : ""));
        }
        System.out.println();
    }

    public static void main(String[] args) throws IOException {
        boolean interactive = args.length > 0 && args[0].equals("--interactive");
        int[] masterData = DataGenerator.generateReservasiHotel();

        int minVal = masterData[0];
        int maxVal = masterData[0];
        for (int v : masterData) {
            if (v < minVal) minVal = v;
            if (v > maxVal) maxVal = v;
        }

        System.out.println("=== TUGAS BESAR ALGORITMA DAN PEMROGRAMAN ===");
        System.out.println("Nama Muhammad Satria Mukti W | Kelompok 11 | Kelas E | Studi Kasus: Reservasi Hotel (Total Harga, Rp)");
        System.out.println("Jumlah data utama: " + masterData.length + " | Min: Rp " + minVal + " | Max: Rp " + maxVal);
        printSample("20 data pertama (Random)", masterData, 20);

        int[] sample100 = DataGenerator.slicePrefix(masterData, 100);
        int[] sortedSample = Arrays.copyOf(sample100, sample100.length);
        BubbleSort.sort(sortedSample);
        printSample("20 data pertama setelah sorting (n=100)", sortedSample, 20);
        System.out.println("Verifikasi terurut ascending: " + BubbleSort.isSortedAscending(sortedSample));

        // 1. Eksperimen Sorting
        System.out.println("\n=== HASIL EKSPERIMEN SORTING (Rata-rata " + REPEATS + " pengulangan) ===");
        System.out.printf("%-16s | %-6s | %-10s | %-14s | %-14s | %-10s%n",
                "Algoritma", "Ukuran", "Kondisi", "Avg Waktu (ns)", "Perbandingan", "Swaps");

        try (PrintWriter sortCsv = new PrintWriter(new FileWriter("hasil_sorting.csv"))) {
            sortCsv.println("Algoritma,Ukuran,Kondisi,RataRataWaktu_ns,Perbandingan,Swaps");
            String[] conditions = {"Random", "Ascending", "Descending"};
            String[] sortAlgos = {"Bubble Sort", "Selection Sort"};

            for (int n : SIZES) {
                int[] baseRandom = DataGenerator.slicePrefix(masterData, n);
                int[] baseAsc = Arrays.copyOf(baseRandom, n);
                Arrays.sort(baseAsc);
                int[] baseDesc = Arrays.copyOf(baseAsc, n);
                BubbleSort.reverseArray(baseDesc);

                for (String cond : conditions) {
                    int[] template = cond.equals("Random") ? baseRandom :
                            (cond.equals("Ascending") ? baseAsc : baseDesc);

                    for (String algo : sortAlgos) {
                        for (int w = 0; w < WARMUP_RUNS; w++) {
                            int[] warmArr = Arrays.copyOf(template, n);
                            if (algo.equals("Bubble Sort")) {
                                BubbleSort.sort(warmArr);
                            } else {
                                SelectionSort.sort(warmArr);
                            }
                        }

                        long totalNs = 0;
                        long comparisons = 0;
                        long swaps = 0;
                        for (int r = 0; r < REPEATS; r++) {
                            int[] testArr = Arrays.copyOf(template, n);
                            long start = System.nanoTime();
                            if (algo.equals("Bubble Sort")) {
                                BubbleSort.Result res = BubbleSort.sort(testArr);
                                comparisons = res.comparisons;
                                swaps = res.swaps;
                            } else {
                                SelectionSort.Result res = SelectionSort.sort(testArr);
                                comparisons = res.comparisons;
                                swaps = res.swaps;
                            }
                            long end = System.nanoTime();
                            if (!BubbleSort.isSortedAscending(testArr)) {
                                throw new IllegalStateException("Sorting gagal pada " + algo + " n=" + n);
                            }
                            totalNs += (end - start);
                        }
                        long avgNs = Math.round((double) totalNs / REPEATS);
                        System.out.printf("%-16s | %-6d | %-10s | %-14d | %-14d | %-10d%n",
                                algo, n, cond, avgNs, comparisons, swaps);
                        sortCsv.printf("%s,%d,%s,%d,%d,%d%n", algo, n, cond, avgNs, comparisons, swaps);
                    }
                }
            }
        }

        // 2. Eksperimen Searching
        System.out.println("\n=== HASIL EKSPERIMEN SEARCHING (Rata-rata " + REPEATS + " pengulangan) ===");
        System.out.printf("%-22s | %-6s | %-16s | %-11s | %-14s | %-12s | %-6s%n",
                "Algoritma", "Ukuran", "Posisi Target", "Target (Rp)", "Avg Waktu (ns)", "Perbandingan", "Indeks");

        try (PrintWriter searchCsv = new PrintWriter(new FileWriter("hasil_searching.csv"))) {
            searchCsv.println("Algoritma,Ukuran,PosisiTarget,TargetNilai,RataRataWaktu_ns,Perbandingan,Indeks");
            String[] searchAlgos = {"Binary Search", "Interpolation Search"};

            for (int n : SIZES) {
                int[] sortedData = DataGenerator.slicePrefix(masterData, n);
                Arrays.sort(sortedData);

                int targetAwal = sortedData[0];
                int targetTengah = sortedData[n / 2];
                int targetAkhir = sortedData[n - 1];
                int targetHilang = findMissingTargetInsideRange(sortedData);

                String[] posLabels = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};
                int[] targets = {targetAwal, targetTengah, targetAkhir, targetHilang};

                for (int t = 0; t < posLabels.length; t++) {
                    String posLabel = posLabels[t];
                    int target = targets[t];

                    for (String algo : searchAlgos) {
                        for (int w = 0; w < 20; w++) {
                            if (algo.equals("Binary Search")) {
                                BinarySearch.search(sortedData, target);
                            } else {
                                InterpolationSearch.search(sortedData, target);
                            }
                        }

                        long totalNs = 0;
                        long comparisons = 0;
                        int foundIdx = -1;
                        for (int r = 0; r < REPEATS; r++) {
                            long start = System.nanoTime();
                            if (algo.equals("Binary Search")) {
                                BinarySearch.Result res = BinarySearch.search(sortedData, target);
                                comparisons = res.comparisons;
                                foundIdx = res.index;
                            } else {
                                InterpolationSearch.Result res = InterpolationSearch.search(sortedData, target);
                                comparisons = res.comparisons;
                                foundIdx = res.index;
                            }
                            long end = System.nanoTime();
                            totalNs += (end - start);
                        }
                        long avgNs = Math.round((double) totalNs / REPEATS);
                        System.out.printf("%-22s | %-6d | %-16s | %-11d | %-14d | %-12d | %-6d%n",
                                algo, n, posLabel, target, avgNs, comparisons, foundIdx);
                        searchCsv.printf("%s,%d,%s,%d,%d,%d,%d%n",
                                algo, n, posLabel, target, avgNs, comparisons, foundIdx);
                    }
                }
            }
        }

        if (interactive) {
            try (Scanner sc = new Scanner(System.in)) {
                int[] data10k = Arrays.copyOf(masterData, masterData.length);
                Arrays.sort(data10k);
                System.out.print("\nMasukkan Total Harga reservasi yang ingin dicari (Rp): ");
                int target = sc.nextInt();
                BinarySearch.Result bin = BinarySearch.search(data10k, target);
                InterpolationSearch.Result interp = InterpolationSearch.search(data10k, target);
                if (bin.index != -1) {
                    System.out.println("Binary Search: Ditemukan di indeks " + bin.index + " (" + bin.comparisons + " perbandingan)");
                } else {
                    System.out.println("Binary Search: Data tidak ditemukan (" + bin.comparisons + " perbandingan)");
                }
                if (interp.index != -1) {
                    System.out.println("Interpolation Search: Ditemukan di indeks " + interp.index + " (" + interp.comparisons + " perbandingan)");
                } else {
                    System.out.println("Interpolation Search: Data tidak ditemukan (" + interp.comparisons + " perbandingan)");
                }
            }
        }
    }
}