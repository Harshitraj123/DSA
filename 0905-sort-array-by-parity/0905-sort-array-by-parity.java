class Solution {
    public void swap(int [] nums,int low,int high){
        int temp=nums[low];
        nums[low]=nums[high];
        nums[high]=temp;
    }
    public int[] sortArrayByParity(int[] nums) {
        int low=0;
        int high=nums.length-1;
        int mid=0;
        while(mid<=high){
            if(nums[mid]%2==0){
                swap(nums,mid,low);
                low++;
                mid++;
            }
            else{
                swap(nums,mid,high);
                high--;
            }
        }
        return nums;
    }
}