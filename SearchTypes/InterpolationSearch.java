package SearchTypes;

public class InterpolationSearch {

    /*🔎 4. Interpolation Search
Works on uniformly distributed sorted arrays.

Improves binary search by estimating position.*/
    public static int interpolationSearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;

        while (low <= high && target >= arr[low] && target <= arr[high]) {
            int pos = low + ((target - arr[low]) * (high - low)) / 
                      (arr[high] - arr[low]);

            if (arr[pos] == target) return pos;
            if (arr[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        System.out.println(interpolationSearch(nums, 30)); // Output: 2
    }
}
