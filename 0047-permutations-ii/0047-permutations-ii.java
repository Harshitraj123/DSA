class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<Integer>curr=new ArrayList<>();
        List<List<Integer>>ans=new ArrayList<>();
        boolean [] used=new boolean[nums.length];
        Arrays.sort(nums);
        solve(nums,curr,ans,used);
        return ans;
    }
    public void solve(int [] nums,List<Integer>curr,List<List<Integer>>ans,boolean [] used){
        if(curr.size()==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(used[i]){
                continue;
            }
            if(i>0 && nums[i]==nums[i-1] && !used[i-1]){
                continue;
            }
            curr.add(nums[i]);
            used[i]=true;
            solve(nums,curr,ans,used);
            curr.remove(curr.size()-1);
            used[i]=false;
        }
    }
}