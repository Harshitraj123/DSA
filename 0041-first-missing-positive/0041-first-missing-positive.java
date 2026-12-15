class Solution {
    public int firstMissingPositive(int[] nums) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]<=0 || nums[i]>nums.length){
                nums[i]=nums.length+1;
            }
        }
        for(int i=0;i<nums.length;i++){
            int num=Math.abs(nums[i]);
            int index=num-1;
            if(num<=nums.length){
                if(nums[index]>0){
                nums[index]=-nums[index]; 
                }
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                return i+1;
            }
        }
        return nums.length+1;
    }
}