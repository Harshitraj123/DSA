class Solution {
    public boolean isPossible(int [] nums, int maxOperations,int mid){
        long operations=0;
        for(int i=0;i<nums.length;i++){
            operations+=(nums[i]-1)/mid;
            if(operations>maxOperations){
                return false;
            }
        }
        return true;
    }
    public int minimumSize(int[] nums, int maxOperations) {
        int low=1;
        int high=Integer.MIN_VALUE;
        for(int num:nums){
            high=Math.max(num,high);
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(nums,maxOperations,mid)){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}