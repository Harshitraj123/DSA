class Solution {
    public List<List<String>> partition(String s){
        List<List<String>> ans=new ArrayList<>();
        List<String> path=new ArrayList<>();
        solve(0,s,path,ans);
        return ans;
    }
    public void solve(int index,String s,List<String> path,List<List<String>> ans){
        if(index==s.length()){
            ans.add(new ArrayList<>(path));
            return;
        }
        for(int i=index;i<s.length();i++){
            String str=s.substring(index,i+1);
            if(isPalindrome(str)){
                path.add(str);
                solve(i+1,s,path,ans);
                path.remove(path.size()-1);
            }
        }
    }
    private boolean isPalindrome(String s){
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}