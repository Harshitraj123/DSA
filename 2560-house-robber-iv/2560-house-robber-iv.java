class Solution {
    public boolean canWeRob(int [] nums, int k, int mid){
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<=mid){
                count++;
                i++;
            }
            if(count>=k){
                return true;
            } 
        }
        return false;
    }
    public int minCapability(int[] nums, int k) {
        int low=Integer.MAX_VALUE;
        int high=Integer.MIN_VALUE;
        for(int num:nums){
            low=Math.min(num,low);
            high=Math.max(num,high);
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            if(canWeRob(nums,k,mid)){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}