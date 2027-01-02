class Solution {
    public int subsetXORSum(int[] nums) {
        return solve(0,nums,0);
    }
    public int solve(int index,int [] nums,int xorr){
        if(index==nums.length){
            return xorr;
        }
        int pick=solve(index+1,nums,xorr^nums[index]);
        int notPick=solve(index+1,nums,xorr);
        return pick+notPick;
    }
}