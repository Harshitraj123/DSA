class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int left=-1;
        int right=-1;
        int max=nums[0];
        int min=nums[nums.length-1];
        for(int i=1;i<nums.length;i++){
            if(nums[i]<max){
                right=i;
            }
            max=Math.max(max,nums[i]);
            int j=nums.length-i-1;
            if(nums[j]>min){
                left=j;
            }
            min=Math.min(min,nums[j]);
        }
        if(right==-1 && left==-1){
            return 0;
        }
        return right-left+1;
    }
}