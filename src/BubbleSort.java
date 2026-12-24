/**
 * Implementasi algoritma Bubble Sort (Ascending) dengan early-exit flag.
 */
public class BubbleSort {

    public static class Result {
        public final long comparisons;
        public final long swaps;

        public Result(long comparisons, long swaps) {
            this.comparisons = comparisons;
            this.swaps = swaps;
        }
    }

    /**
     * Bubble Sort (Ascending) dengan early-exit flag.
     * Setiap perbandingan arr[j] > arr[j + 1] dihitung 1 perbandingan.
     */
    public static Result sort(int[] arr) {
        int n = arr.length;
        long comparisons = 0;
        long swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                comparisons++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return new Result(comparisons, swaps);
    }

    /**
     * Utilitas untuk memverifikasi apakah array sudah terurut ascending.
     */
    public static boolean isSortedAscending(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Utilitas untuk membalik urutan array menjadi descending.
     */
    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}