class Solution {
    public boolean canWePlace(int [] nums,int d,long dist){
        long prev=nums[0];
        for(int i=1;i<nums.length;i++){
            long curr=Math.max(nums[i],prev+dist);
            if(curr>(long)nums[i]+d){
                return false;
            }
            prev=curr;
        }
        return true;
    }
    public int maxPossibleScore(int[] start, int d) {
        Arrays.sort(start);
        long low=0;
        long high=(long) start[start.length-1]+d-start[0];
        while(low<=high){
            long mid=low+(high-low)/2;
            if(canWePlace(start,d,mid)){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return (int) high;
    }
}