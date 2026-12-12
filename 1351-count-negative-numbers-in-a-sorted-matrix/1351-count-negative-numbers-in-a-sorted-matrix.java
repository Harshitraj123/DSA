class Solution {
    public int countNegative(int []nums){
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]<0){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }

        return nums.length-low;
    }
    public int countNegatives(int[][] grid) {
        int count=0;
        for(int i=0;i<grid.length;i++){
            count+=countNegative(grid[i]);
        }
        return count;
    }
}