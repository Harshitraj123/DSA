class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        int [] ans=new int[n];
        int low=0;
        int high=n-1;
        int index=n-1;
        while(low<=high){
            int leftsquare=nums[low]*nums[low];
            int rightsquare=nums[high]*nums[high];
            if(leftsquare>rightsquare){
                ans[index]=leftsquare;
                low++;
            }
            else{
                ans[index]=rightsquare;
                high--;
            }
            index--;
        }
        return ans;
    }
}