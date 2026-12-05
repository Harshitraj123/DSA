class Solution {
    public int minArray(int [] time){
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<time.length;i++){
            ans=Math.min(ans,time[i]);
        }
        return ans;
    }
    public long totalHours(int [] time,long mid){
        long totalHours=0;
        for(int i=0;i<time.length;i++){
            totalHours+=((long)mid/time[i]);
        }
        return totalHours;
    }
    public long minimumTime(int[] time, int totalTrips) {
        long low=1;
        long high=(long) minArray(time)*totalTrips;
        while(low<=high){
            long mid=low+(high-low)/2;
            long totalH=totalHours(time,mid);
            if(totalH>=totalTrips){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}