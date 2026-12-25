class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n=nums.length;
        int [] ans=new int[n];
        int windowsize=2*k+1;
        for(int i=0;i<n;i++){
            if(i<k || i>=n-k){
                ans[i]=-1;
            }
        }
        if(windowsize>n){
            return ans;
        }
        long sum=0;
        for(int i=0;i<windowsize;i++){
            sum+=nums[i];
        }
        ans[k]=(int)(sum/windowsize);
        for(int i=windowsize;i<n;i++){
            sum+=nums[i]-nums[i-windowsize];
            ans[i-k]=(int)(sum/windowsize);
        }
        return ans;
    }
}