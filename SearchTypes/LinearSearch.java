package SearchTypes;

public class LinearSearch {
    /*🔎 1. Linear Search
Simple method: check each element one by one.

Works on unsorted arrays/lists.*/
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        int[] nums = {5, 3, 8, 4, 2};
        System.out.println(linearSearch(nums, 4)); // Output: 3
    }
}
