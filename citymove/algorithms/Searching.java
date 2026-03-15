package citymove.algorithms;

public class Searching {

    // LINEAR SEARCH - searches unsorted array by key
    public static int linearSearch(int[] arr, int size, int key) {

        for (int i = 0; i < size; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    // BINARY SEARCH - searches sorted array by key (requires sorted input)
    public static int binarySearch(int[] arr, int size, int key) {

        int low = 0;
        int high = size - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
