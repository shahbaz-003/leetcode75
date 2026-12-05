
class Solution {
    public int splitArray(int[] nums, int k) {

        int low = 0;
        int high = 0;

        // Find minimum and maximum possible answers
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        // Binary Search
        while (low < high) {

            int mid = low + (high - low) / 2;

            if (canSplit(nums, k, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    // Greedy function to check splitting
    public boolean canSplit(int[] nums, int k, int mid) {

        int count = 1;
        int sum = 0;

        for (int num : nums) {

            if (sum + num > mid) {
                count++;
                sum = num;
            } else {
                sum += num;
            }
        }

        return count <= k;
    }
}
