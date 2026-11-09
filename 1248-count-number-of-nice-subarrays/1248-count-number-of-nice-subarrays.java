class Solution {
    public int atMost(int [] nums,int goal){
        if(goal<0){
            return 0;
        }
        int left=0;
        int sum=0;
        int count=0;
        for(int r=0;r<nums.length;r++){
            sum+=nums[r]%2;
            while(sum>goal){
                sum=sum-nums[left]%2;
                left++;
            }
            count+=r-left+1;
        }
        return count;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums,k)-atMost(nums,k-1);
    }
}