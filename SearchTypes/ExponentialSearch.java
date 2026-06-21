package SearchTypes;

import java.util.Arrays;

public class ExponentialSearch {
    /*🔎 5. Exponential Search
Useful for unbounded/infinite lists.

First find range, then apply binary search.*/
    public static int exponentialSearch(int[] arr, int target) {
        if (arr[0] == target) return 0;
        int i = 1;
        while (i < arr.length && arr[i] <= target) {
            i *= 2;
        }
        return Arrays.binarySearch(arr, i/2, Math.min(i, arr.length), target);
    }

    public static void main(String[] args) {
        int[] nums = {2, 4, 6, 8, 10, 12, 14};
        System.out.println(exponentialSearch(nums, 10)); // Output: 4
    }
}
