package SearchTypes;

public class JumpSearch {

    /*🔎 3. Jump Search
Works on sorted arrays.

Jumps ahead by fixed steps, then does linear search in the block.*/
    public static int jumpSearch(int[] arr, int target) {
        int n = arr.length;
        int step = (int)Math.sqrt(n);
        int prev = 0;

        while (arr[Math.min(step, n) - 1] < target) {
            prev = step;
            step += (int)Math.sqrt(n);
            if (prev >= n) return -1;
        }

        for (int i = prev; i < Math.min(step, n); i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 7, 9, 11};
        System.out.println(jumpSearch(nums, 7)); // Output: 3
    }
}
