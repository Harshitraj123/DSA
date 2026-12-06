class Solution {
    public boolean canWePlace(int [] nums,int k,int dist){
        int candy=1;
        int prev=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]-prev>=dist){
                candy++;
                prev=nums[i];
            }
            if(candy>=k){
                return true;
            }
        }
        return false;
    }
    public int maximumTastiness(int[] price, int k) {
        Arrays.sort(price);
        int low=0;
        int high=price[price.length-1]-price[0];
        while(low<=high){
            int mid=low+(high-low)/2;
            if(canWePlace(price,k,mid)){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return high;
    }
}