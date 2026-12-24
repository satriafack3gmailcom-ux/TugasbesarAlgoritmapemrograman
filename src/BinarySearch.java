/**
 * Implementasi algoritma Binary Search pada array terurut ascending.
 */
public class BinarySearch {

    public static class Result {
        public final int index;
        public final long comparisons;

        public Result(int index, long comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }
    }

    /**
     * Binary Search pada array terurut ascending.
     * Menghitung setiap pemeriksaan elemen arr[mid] terhadap target.
     */
    public static Result search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        long comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            if (arr[mid] == target) {
                return new Result(mid, comparisons);
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return new Result(-1, comparisons);
    }
}