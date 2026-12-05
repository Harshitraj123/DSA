class Solution {
    public int maxArray(int [] nums){
        int ans=Integer.MIN_VALUE;
        for(int num:nums){
            ans=Math.max(ans,num);
        }
        return ans;
    }
    public int totalStores(int [] nums,int mid){
        int stores=0;
        for(int i=0;i<nums.length;i++){
            stores+=(nums[i]+mid-1)/mid;
        }
        return stores;
    }
    public int minimizedMaximum(int n, int[] quantities) {
        int low=1;
        int high=maxArray(quantities);
        while(low<=high){
            int mid=low+(high-low)/2;
            int stores=totalStores(quantities,mid);
            if(stores<=n){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}