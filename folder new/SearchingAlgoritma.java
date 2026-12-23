/**
 * Implementasi algoritma searching pada array terurut ascending:
 * 1. Binary Search
 * 2. Interpolation Search
 */
public class SearchingAlgoritma {

    public static class SearchResult {
        public final int index;
        public final long comparisons;

        public SearchResult(int index, long comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }
    }

    /**
     * Binary Search pada array terurut ascending.
     * Menghitung setiap pemeriksaan elemen arr[mid] terhadap target.
     */
    public static SearchResult binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        long comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            if (arr[mid] == target) {
                return new SearchResult(mid, comparisons);
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return new SearchResult(-1, comparisons);
    }

    /**
     * Interpolation Search pada array terurut ascending.
     * Menggunakan long saat perkalian untuk mencegah integer overflow.
     * Menghitung setiap pemeriksaan elemen arr[pos] terhadap target.
     */
    public static SearchResult interpolationSearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        long comparisons = 0;

        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (arr[high] == arr[low]) {
                comparisons++;
                if (arr[low] == target) {
                    return new SearchResult(low, comparisons);
                }
                break;
            }

            int pos = low + (int) (((long) (target - arr[low]) * (high - low)) / (arr[high] - arr[low]));
            if (pos < low || pos > high) {
                break;
            }

            comparisons++;
            if (arr[pos] == target) {
                return new SearchResult(pos, comparisons);
            } else if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }
        return new SearchResult(-1, comparisons);
    }
}

