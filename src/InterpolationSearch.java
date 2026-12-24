/**
 * Implementasi algoritma Interpolation Search pada array terurut ascending.
 */
public class InterpolationSearch {

    public static class Result {
        public final int index;
        public final long comparisons;

        public Result(int index, long comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }
    }

    /**
     * Interpolation Search pada array terurut ascending.
     * Menggunakan long saat perkalian untuk mencegah integer overflow.
     * Menghitung setiap pemeriksaan elemen arr[pos] terhadap target.
     */
    public static Result search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        long comparisons = 0;

        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (arr[high] == arr[low]) {
                comparisons++;
                if (arr[low] == target) {
                    return new Result(low, comparisons);
                }
                break;
            }

            int pos = low + (int) (((long) (target - arr[low]) * (high - low)) / (arr[high] - arr[low]));
            if (pos < low || pos > high) {
                break;
            }

            comparisons++;
            if (arr[pos] == target) {
                return new Result(pos, comparisons);
            } else if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }
        return new Result(-1, comparisons);
    }
}