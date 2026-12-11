class Solution {
    public boolean isPossible(int n , int [] nums,long mid){
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=Math.min(nums[i],mid);
        }
        return sum>=n*mid;
    }
    public long maxRunTime(int n, int[] batteries) {
        long low=1;
        long total=0;
        for(int i=0;i<batteries.length;i++){
            total+=batteries[i];
        }
        long high=total/n;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(isPossible(n,batteries,mid)){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return high;
    }
}