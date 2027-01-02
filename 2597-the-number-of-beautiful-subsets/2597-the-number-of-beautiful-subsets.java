class Solution {
    public int beautifulSubsets(int[] nums, int k) {
        List<Integer> ans=new ArrayList<>();
        return solve(0,nums,k,ans);
    }
    public int solve(int index,int [] nums,int k,List<Integer> ans){
        if(index==nums.length){
            if(ans.isEmpty()){
                return 0;
            }
            return 1;
        }
        int pick=0;
        if(!ans.contains(nums[index]-k) && !ans.contains(nums[index]+k)){
            ans.add(nums[index]);
            pick=solve(index+1,nums,k,ans);
            ans.remove(ans.size()-1);
        }
        int notPick=solve(index+1,nums,k,ans);
        return pick+notPick;
    }
}