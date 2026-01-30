import java.util.*;

public class shortestUnsortedSubarray {

    // Helper: shortest unsorted subarray inside ONE window
    private static int shortestUnsortedSubArrayy(int[] arr) {
        int n = arr.length;

        int max = arr[0];
        int right = -1;

        for (int i = 1; i < n; i++) {
            if (arr[i] < max) {
                right = i;
            } else {
                max = arr[i];
            }
        }

        if (right == -1) return 0;

        int min = arr[n - 1];
        int left = -1;

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] > min) {
                left = i;
            } else {
                min = arr[i];
            }
        }

        return right - left + 1;
    }

    public static int[] slidingWindowUnsorted(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {
            int[] window = new int[k];
            for (int j = 0; j < k; j++) {
                window[j] = nums[i + j];
            }
            ans[i] = shortestUnsortedSubArrayy(window);
        }

        return ans;
    }

    // ✅ MAIN METHOD (THIS WAS MISSING / BROKEN BEFORE)
    public static void main(String[] args) {

        int[] nums1 = {3, 1, 2, 4, 5};
        int k1 = 4;
        System.out.println(Arrays.toString(slidingWindowUnsorted(nums1, k1)));
        // Expected: [3, 0]

        int[] nums2 = {1, 2, 3, 4, 5};
        int k2 = 3;
        System.out.println(Arrays.toString(slidingWindowUnsorted(nums2, k2)));
        // Expected: [0, 0, 0]

        int[] nums3 = {4, 3, 2, 1};
        int k3 = 2;
        System.out.println(Arrays.toString(slidingWindowUnsorted(nums3, k3)));
        // Expected: [2, 2, 2]

        int[] nums4 = {2, 6, 4, 8, 10, 9, 15};
        int k4 = 5;
        System.out.println(Arrays.toString(slidingWindowUnsorted(nums4, k4)));
        // Expected: [3, 0, 3]
    }
}
