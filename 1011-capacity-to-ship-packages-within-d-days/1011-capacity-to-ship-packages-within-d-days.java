class Solution {
    public int calculateDays(int[] weights, long cap) {
        int days = 1;
        long load = 0;
        for (int i = 0; i < weights.length; i++) {
            if (load + weights[i] > cap) {
                days++;
                load = weights[i];
            } 
            else {
                load += weights[i];
            }
        }
        return days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;
        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int numberOfDays = calculateDays(weights, mid);
            if (numberOfDays <= days) {
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }
        return low;
    }
}