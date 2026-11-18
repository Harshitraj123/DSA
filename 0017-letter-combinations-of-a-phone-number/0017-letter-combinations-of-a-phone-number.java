class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if(digits.length()==0){
            return ans;
        }
        String[] map = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };
        StringBuilder sb=new StringBuilder();
        solve(0,digits,map,sb,ans);
        return ans;
    }
    public void solve(int index,String digits,String[]map,StringBuilder sb,List<String> ans){
        if(index==digits.length()){
            ans.add(sb.toString());
            return;
        }
        int digit=digits.charAt(index)-'0';
        String letters=map[digit];
        for(int i=0;i<letters.length();i++){
            sb.append(letters.charAt(i));
            solve(index+1,digits,map,sb,ans);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}