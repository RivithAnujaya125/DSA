import java.util.Arrays;

// Sorting Algorithms - Submission 4
public class SortingAlgorithms {

    // -------------------------------------------------------
    // Bubble Sort - O(n^2) time, O(1) space
    // Repeatedly compare adjacent elements and swap if out of order
    // -------------------------------------------------------
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // -------------------------------------------------------
    // Optimized Bubble Sort - O(n^2) worst, O(n) best case
    // Stops early if no swaps occurred in a pass (already sorted)
    // -------------------------------------------------------
    public static void optimizedBubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // no swaps means the array is already sorted
            if (!swapped) {
                System.out.println("[Optimized Bubble] Early exit at pass " + (i + 1));
                break;
            }
        }
    }

    // -------------------------------------------------------
    // Insertion Sort - O(n^2) worst, O(n) best case, O(1) space
    // Builds sorted section one element at a time
    // -------------------------------------------------------
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            // shift elements greater than key one position right
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // helper to print array
    private static void print(String label, int[] arr) {
        System.out.println(label + Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int[] original = {64, 34, 25, 12, 22, 11, 90};

        int[] arr1 = Arrays.copyOf(original, original.length);
        bubbleSort(arr1);
        print("Bubble Sort:           ", arr1);

        int[] arr2 = Arrays.copyOf(original, original.length);
        optimizedBubbleSort(arr2);
        print("Optimized Bubble Sort: ", arr2);

        // test early exit on already sorted
        int[] sorted = {1, 2, 3, 4, 5};
        optimizedBubbleSort(sorted);
        print("Already sorted:        ", sorted);

        int[] arr3 = Arrays.copyOf(original, original.length);
        insertionSort(arr3);
        print("Insertion Sort:        ", arr3);
    }
}
