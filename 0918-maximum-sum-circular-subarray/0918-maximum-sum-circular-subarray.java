class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalsum=0;
        int currentmax=0;
        int maxsum=Integer.MIN_VALUE;
        int currentmin=0;
        int minsum=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            currentmax=Math.max(nums[i],nums[i]+currentmax);
            maxsum=Math.max(maxsum,currentmax);
            currentmin=Math.min(nums[i],nums[i]+currentmin);
            minsum=Math.min(minsum,currentmin);
            totalsum+=nums[i];
        }
        if(maxsum<0){
            return maxsum;
        }
        return Math.max(maxsum,totalsum-minsum);
    }
}