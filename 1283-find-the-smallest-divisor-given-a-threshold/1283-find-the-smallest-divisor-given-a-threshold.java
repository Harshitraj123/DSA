class Solution {
    public long totalSum(int[] nums, long divisor, long threshold) {
        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            long value = (nums[i] + divisor - 1) / divisor;
            sum += value;
            if (sum > threshold) {
                return sum;
            }
        }
        return sum;
    }
    public int maxNum(int[] nums) {
        int max = Integer.MIN_VALUE;
        for (int n : nums) {
            max = Math.max(max, n);
        }
        return max;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = maxNum(nums);
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long total = totalSum(nums, mid, threshold);
            if (total <= threshold) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}