class Solution {
    public boolean isPossible(int [] nums,long k,long mid){
        long children=0;
        for(int i=0;i<nums.length;i++){
            children+=nums[i]/mid;
        }
        return children>=k;
    }
    public int maximumCandies(int[] candies, long k) {
        int low=1;
        int high=Integer.MIN_VALUE;
        for(int i=0;i<candies.length;i++){
            high=Math.max(high,candies[i]);
        }
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(candies,k,mid)){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return high;
    }
}