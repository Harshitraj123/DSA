class Solution {
    public int distinctSubseqII(String s) {
       int mod=1000000007;
       int n=s.length();
       long [] dp=new long[n+1];
       int [] prev=new int[26];
       Arrays.fill(prev,-1);
       dp[0]=1;
       for(int i=1;i<=n;i++){
        int index=s.charAt(i-1)-'a';
        dp[i]=(2*dp[i-1])%mod;
        if(prev[index]!=-1){
            dp[i]=(dp[i]-dp[prev[index]-1]+mod)%mod;
        }
        prev[index]=i;
       }
       return (int)((dp[n]-1+mod)%mod);
    }
}