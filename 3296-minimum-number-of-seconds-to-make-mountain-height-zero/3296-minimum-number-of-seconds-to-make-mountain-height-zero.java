class Solution {
    public boolean isPossible(int [] nums,int mountainHeight,long mid){
        long height=0;
        for(int n:nums){
            long time=0;
            long x=1;
            while(time+n*x<=mid){
                time=time+n*x;
                height++;
                x++;
                if(height>=mountainHeight){
                    return true;
                }
            }
        }
        return false;
    }
    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        int fastest=Integer.MAX_VALUE;
        for(int n:workerTimes){
            fastest=Math.min(fastest,n);
        }
        long low=1;
        long high=(long) fastest*mountainHeight*(mountainHeight+1)/2;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(isPossible(workerTimes,mountainHeight,mid)){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}