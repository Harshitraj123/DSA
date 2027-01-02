class Solution {
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<Integer> curr=new ArrayList<>();        
        List<List<Integer>> ans=new ArrayList<>();        
        solve(0,nums,curr,ans);
        return ans;
    }
    public void solve(int index,int [] nums,List<Integer> curr,List<List<Integer>> ans){
        if(index==nums.length){
            if(curr.size()>=2){
                ans.add(new ArrayList<>(curr));
            }
            return;
        }
        if(curr.isEmpty() || nums[index]>=curr.get(curr.size()-1)){
            curr.add(nums[index]);
            solve(index+1,nums,curr,ans);
            curr.remove(curr.size()-1);
        }
        if(curr.isEmpty()|| nums[index]!=curr.get(curr.size()-1)){
            solve(index+1,nums,curr,ans);
        }
    }
}