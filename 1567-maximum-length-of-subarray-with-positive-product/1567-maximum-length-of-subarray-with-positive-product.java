class Solution {
    public int getMaxLen(int[] nums) {
        int prefix=1;
        int suffix=1;
        int prefixlen=0;
        int suffixlen=0;
        int ans=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                prefix=1;
                prefixlen=0;
            }
            else{
                if(nums[i]>0){
                    prefix*=1;
                }
                else{
                    prefix*=-1;
                }
                prefixlen++;
                if(prefix>0){
                    ans=Math.max(ans,prefixlen);
                }
            }
            if(nums[nums.length-1-i]==0){
                suffix=1;
                suffixlen=0;
            }
            else{
                if(nums[nums.length-1-i]>0){
                    suffix*=1;
                }
                else{
                    suffix*=-1;
                }
                suffixlen++;
                if(suffix>0){
                    ans=Math.max(ans,suffixlen);
                }
            }
        }
        return ans;
    }
}