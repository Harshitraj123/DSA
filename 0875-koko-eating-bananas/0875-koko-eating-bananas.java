class Solution {
    int findMax(int[] piles) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < piles.length; i++) {
            max = Math.max(max, piles[i]);
        }
        return max;
    }
    long calculateTotalHours(int[] piles, int hourly) {
        long totalH = 0;
        for (int i = 0; i < piles.length; i++) {
            totalH += ((long) piles[i] + hourly - 1) / hourly;
        }
        return totalH;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = findMax(piles);
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long totalH = calculateTotalHours(piles, mid);
            if (totalH <= h) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}