public class SortingAlgoritma {

    public static class SortResult {
        public final long comparisons;
        public final long swaps;

        public SortResult(long comparisons, long swaps) {
            this.comparisons = comparisons;
            this.swaps = swaps;
        }
    }

    /**
     * Bubble Sort (Ascending) dengan early-exit flag.
     * Setiap perbandingan arr[j] > arr[j + 1] dihitung 1 perbandingan.
     */
    public static SortResult bubbleSort(int[] arr) {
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
        return new SortResult(comparisons, swaps);
    }

    /**
     * Selection Sort (Ascending).
     * Setiap perbandingan arr[j] < arr[minIdx] dihitung 1 perbandingan.
     */
    public static SortResult selectionSort(int[] arr) {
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
        return new SortResult(comparisons, swaps);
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


