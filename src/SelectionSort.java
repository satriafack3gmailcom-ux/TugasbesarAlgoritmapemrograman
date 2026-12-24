/**
 * Implementasi algoritma Selection Sort (Ascending).
 */
public class SelectionSort {

    public static class Result {
        public final long comparisons;
        public final long swaps;

        public Result(long comparisons, long swaps) {
            this.comparisons = comparisons;
            this.swaps = swaps;
        }
    }

    /**
     * Selection Sort (Ascending).
     * Setiap perbandingan arr[j] < arr[minIdx] dihitung 1 perbandingan.
     */
    public static Result sort(int[] arr) {
        int n = arr.length;
        long comparisons = 0;
        long swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                int temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
                swaps++;
            }
        }
        return new Result(comparisons, swaps);
    }
}