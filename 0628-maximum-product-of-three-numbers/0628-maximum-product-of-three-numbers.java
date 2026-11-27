class Solution {
    public int maximumProduct(int[] nums) {
        int maxi1=Integer.MIN_VALUE;
        int maxi2=Integer.MIN_VALUE;
        int maxi3=Integer.MIN_VALUE;
        int mini1=Integer.MAX_VALUE;
        int mini2=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>maxi1){
                maxi3=maxi2;
                maxi2=maxi1;
                maxi1=nums[i];
            }
            else if(nums[i]>maxi2){
                maxi3=maxi2;
                maxi2=nums[i];
            }
            else if(nums[i]>maxi3){
                maxi3=nums[i];
            }
            if(nums[i]<mini1){
                mini2=mini1;
                mini1=nums[i];
            }
            else if(nums[i]<mini2){
                mini2=nums[i];
            }
        }
        int ans1=maxi1*maxi2*maxi3;
        int ans2=maxi1*mini1*mini2;
        return Math.max(ans1,ans2);
    }
}