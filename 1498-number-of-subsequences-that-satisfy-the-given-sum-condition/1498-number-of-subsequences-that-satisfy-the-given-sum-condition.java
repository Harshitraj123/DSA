class Solution {
    public int numSubseq(int[] nums, int target) {
        Arrays.sort(nums);
        int count=0;
        final int MOD=1000000007;
        int [] pow=new int[nums.length];
        pow[0]=1;
        for(int i=1;i<nums.length;i++){
            pow[i]=(pow[i-1]*2)%MOD;
        }
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            if(nums[low]+nums[high]<=target){
                count=(count+pow[high-low])%MOD;
                low++;
            }
            else{
                high--;
            }
        }
        return count;
    }
}