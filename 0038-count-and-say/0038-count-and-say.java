class Solution {
    public String countAndSay(int n) {
        if(n==1){
            return "1";
        }
        String ans=countAndSay(n-1);
        StringBuilder sb=new StringBuilder();
        int count=1;
        for(int i=1;i<ans.length();i++){
            if(ans.charAt(i)==ans.charAt(i-1)){
                count++;
            }
            else{
                sb.append(count);
                sb.append(ans.charAt(i-1));
                count=1;
            }
        }
        sb.append(count);
        sb.append(ans.charAt(ans.length()-1));
        return sb.toString();
    }
}