import java.util.Arrays;

// Sorting Algorithms - Submission 5
public class AdvancedSortingAlgorithms {

    // -------------------------------------------------------
    // Optimized Insertion Sort (Shell Sort style gap reduction)
    // Uses gap sequences to reduce comparisons - O(n log n) to O(n^1.5)
    // -------------------------------------------------------
    public static void optimizedInsertionSort(int[] arr) {
        int n = arr.length;
        // Knuth's gap sequence: ..., 13, 4, 1
        int gap = 1;
        while (gap < n / 3) {
            gap = gap * 3 + 1;
        }

        while (gap >= 1) {
            // insertion sort with current gap
            for (int i = gap; i < n; i++) {
                int key = arr[i];
                int j = i - gap;
                while (j >= 0 && arr[j] > key) {
                    arr[j + gap] = arr[j];
                    j -= gap;
                }
                arr[j + gap] = key;
            }
            gap /= 3;
        }
    }

    // -------------------------------------------------------
    // Selection Sort - O(n^2) time, O(1) space
    // Find minimum in unsorted section, swap to correct position
    // -------------------------------------------------------
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
    }

    // -------------------------------------------------------
    // Merge Sort - O(n log n) time, O(n) space
    // Divide and conquer: split, sort halves, merge back
    // -------------------------------------------------------
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArr  = new int[n1];
        int[] rightArr = new int[n2];

        for (int i = 0; i < n1; i++) leftArr[i]  = arr[left + i];
        for (int j = 0; j < n2; j++) rightArr[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }
        while (i < n1) arr[k++] = leftArr[i++];
        while (j < n2) arr[k++] = rightArr[j++];
    }

    // -------------------------------------------------------
    // Quick Sort - O(n log n) average, O(n^2) worst, O(log n) space
    // Divide around pivot; elements < pivot left, > pivot right
    // -------------------------------------------------------
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    // last element as pivot (Lomuto partition)
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    private static void print(String label, int[] arr) {
        System.out.println(label + Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int[] original = {64, 34, 25, 12, 22, 11, 90, 5, 47};

        int[] arr1 = Arrays.copyOf(original, original.length);
        optimizedInsertionSort(arr1);
        print("Optimized Insertion Sort: ", arr1);

        int[] arr2 = Arrays.copyOf(original, original.length);
        selectionSort(arr2);
        print("Selection Sort:           ", arr2);

        int[] arr3 = Arrays.copyOf(original, original.length);
        mergeSort(arr3, 0, arr3.length - 1);
        print("Merge Sort:               ", arr3);

        int[] arr4 = Arrays.copyOf(original, original.length);
        quickSort(arr4, 0, arr4.length - 1);
        print("Quick Sort:               ", arr4);
    }
}
