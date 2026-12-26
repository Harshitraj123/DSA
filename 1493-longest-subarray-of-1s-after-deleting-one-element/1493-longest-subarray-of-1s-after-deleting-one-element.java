class Solution {
    public int longestSubarray(int[] nums) {
        int left=0;
        int maxlen=0;
        int zeros=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                zeros++;
            }
            if(zeros>1){
                while(nums[left]!=0){
                    left++;
                }
                left++;
                zeros--;
            }
            maxlen=Math.max(maxlen,right-left);
        }
        return maxlen;
    }
}