class Solution {
    public int lastRemaining(int n) {
        return solve(n,true);
    }
    public int solve(int n,boolean left){
        if(n==1){
            return 1;
        }
        int ans=solve(n/2,!left);
        if(left){
            return 2*ans;
        }
        else{
            if(n%2==0){
                return 2*ans-1;
            }
            else{
                return 2*ans;
            }
        }
    }
}