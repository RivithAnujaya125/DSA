import java.util.Arrays;

// Optimized Quick Sort
// Improvements: median-of-three pivot, insertion sort for small subarrays, 3-way partition
public class OptimizedQuickSort {

    private static final int INSERTION_SORT_THRESHOLD = 10;

    // -------------------------------------------------------
    // 3-Way Quick Sort (Dutch National Flag partition)
    // Handles duplicates efficiently: O(n log n) even with many duplicates
    // -------------------------------------------------------
    public static void quickSort3Way(int[] arr, int low, int high) {
        if (low >= high) return;

        // use insertion sort for small subarrays
        if (high - low < INSERTION_SORT_THRESHOLD) {
            insertionSort(arr, low, high);
            return;
        }

        // median-of-three pivot selection
        int mid = low + (high - low) / 2;
        medianOfThree(arr, low, mid, high);
        int pivot = arr[low];

        // 3-way partition: lt...i elements < pivot, i..gt elements = pivot, gt...high elements > pivot
        int lt = low, gt = high, i = low + 1;

        while (i <= gt) {
            if (arr[i] < pivot) {
                swap(arr, lt++, i++);
            } else if (arr[i] > pivot) {
                swap(arr, i, gt--);
            } else {
                i++;
            }
        }

        quickSort3Way(arr, low, lt - 1);
        quickSort3Way(arr, gt + 1, high);
    }

    // Median-of-three: picks median of arr[low], arr[mid], arr[high] and puts it at arr[low]
    private static void medianOfThree(int[] arr, int low, int mid, int high) {
        if (arr[low] > arr[mid])   swap(arr, low, mid);
        if (arr[low] > arr[high])  swap(arr, low, high);
        if (arr[mid] < arr[high])  swap(arr, low, mid);
        // arr[low] now holds the median
    }

    private static void insertionSort(int[] arr, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= low && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static void print(String label, int[] arr) {
        System.out.println(label + Arrays.toString(arr));
    }

    public static void main(String[] args) {
        // general case
        int[] arr1 = {64, 34, 25, 12, 22, 11, 90, 5, 47, 38};
        quickSort3Way(arr1, 0, arr1.length - 1);
        print("Optimized Quick Sort (general):    ", arr1);

        // many duplicates - where 3-way shines
        int[] arr2 = {5, 3, 5, 1, 3, 5, 7, 1, 3, 5, 2, 5};
        quickSort3Way(arr2, 0, arr2.length - 1);
        print("Optimized Quick Sort (duplicates): ", arr2);

        // already sorted (insertion sort on small arrays handles this)
        int[] arr3 = {1, 2, 3, 4, 5, 6, 7, 8};
        quickSort3Way(arr3, 0, arr3.length - 1);
        print("Optimized Quick Sort (sorted):     ", arr3);

        // reverse sorted
        int[] arr4 = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        quickSort3Way(arr4, 0, arr4.length - 1);
        print("Optimized Quick Sort (reverse):    ", arr4);
    }
}
