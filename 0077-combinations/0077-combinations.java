class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>curr=new ArrayList<>();
        solve(1,n,k,curr,ans);
        return ans;
    }
    public void solve(int num,int n,int combo,List<Integer>curr,List<List<Integer>> ans){
        if(combo==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(num>n){
            return;
        }
        curr.add(num);
        solve(num+1,n,combo-1,curr,ans);
        curr.remove(curr.size()-1);
        solve(num+1,n,combo,curr,ans);
    }
}