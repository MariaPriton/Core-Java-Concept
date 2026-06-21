package SortingTypes;

import java.util.Arrays;

public class SortingExamples {

    // 1. Bubble Sort
    /*1. Bubble Sort
Idea: Repeatedly swap adjacent elements if they are in the wrong order.

Complexity: O(n²)*/
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    // 2. Selection Sort
    /*2. Selection Sort
Idea: Select the smallest element and place it at the beginning.

Complexity: O(n²)*/
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i+1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) minIndex = j;
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // 3. Insertion Sort
    /*3. Insertion Sort
Idea: Build sorted array one element at a time.

Complexity: O(n²), but efficient for small or nearly sorted arrays.*/
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }

    // 4. Merge Sort
    /*4. Merge Sort
Idea: Divide array into halves, sort recursively, then merge.

Complexity: O(n log n), stable.*/
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid+1, right);
            merge(arr, left, mid, right);
        }
    }
    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1, n2 = right - mid;
        int[] L = new int[n1], R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[left+i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid+1+j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // 5. Quick Sort

    /*5. Quick Sort
Idea: Partition array around a pivot, recursively sort partitions.

Complexity: O(n log n) average, O(n²) worst case.*/
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi-1);
            quickSort(arr, pi+1, high);
        }
    }
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high], i = low-1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        int temp = arr[i+1]; arr[i+1] = arr[high]; arr[high] = temp;
        return i+1;
    }

    // 6. Heap Sort
    /*6. Heap Sort
Idea: Build a max heap, repeatedly extract maximum.

Complexity: O(n log n), not stable.*/
    public static void heapSort(int[] arr) {
        int n = arr.length;
        for (int i = n/2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n-1; i > 0; i--) {
            int temp = arr[0]; arr[0] = arr[i]; arr[i] = temp;
            heapify(arr, i, 0);
        }
    }
    private static void heapify(int[] arr, int n, int i) {
        int largest = i, l = 2*i+1, r = 2*i+2;
        if (l < n && arr[l] > arr[largest]) largest = l;
        if (r < n && arr[r] > arr[largest]) largest = r;
        if (largest != i) {
            int swap = arr[i]; arr[i] = arr[largest]; arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }

    /*7. Counting Sort
Idea: Count occurrences of each element, reconstruct sorted array.

Complexity: O(n + k), where k = range of input.*/
    public void countingSort(int[] arr, int max) {
        int[] count = new int[max+1];
        for (int num : arr) count[num]++;
        int index = 0;
        for (int i = 0; i <= max; i++) {
            while (count[i]-- > 0) arr[index++] = i;
        }
    }





    // Utility to print arrays
    private static void printArray(String name, int[] arr) {
        System.out.println(name + ": " + Arrays.toString(arr));
    }

    // Main method to test all sorts
    public static void main(String[] args) {
        int[] nums = {64, 25, 12, 22, 11};

        int[] arr1 = nums.clone();
        bubbleSort(arr1);
        printArray("Bubble Sort", arr1);

        int[] arr2 = nums.clone();
        selectionSort(arr2);
        printArray("Selection Sort", arr2);

        int[] arr3 = nums.clone();
        insertionSort(arr3);
        printArray("Insertion Sort", arr3);

        int[] arr4 = nums.clone();
        mergeSort(arr4, 0, arr4.length-1);
        printArray("Merge Sort", arr4);

        int[] arr5 = nums.clone();
        quickSort(arr5, 0, arr5.length-1);
        printArray("Quick Sort", arr5);

        int[] arr6 = nums.clone();
        heapSort(arr6);
        printArray("Heap Sort", arr6);
    }
}
