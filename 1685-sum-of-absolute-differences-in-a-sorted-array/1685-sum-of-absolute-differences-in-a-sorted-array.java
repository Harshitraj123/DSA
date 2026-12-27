class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int rightsum=0;
        int leftsum=0;
        int [] ans=new int[nums.length];
        for(int num:nums){
            rightsum+=num;
        }
        for(int i=0;i<nums.length;i++){
            rightsum-=nums[i];
            int leftDiff=nums[i]*(i)-leftsum;
            int rightDiff=rightsum-nums[i]*(nums.length-i-1);
            ans[i]=leftDiff+rightDiff;
            leftsum+=nums[i];
        }
        return ans;
    }
}