class Solution {
    private static final long MOD=1000000007L;
    public long count(long base,long n){
        if(n==0){
            return 1;
        }
        if(n%2==1){
            return (count(base,n-1)*base)%MOD;
        }
        long half=count(base,n/2);
        return (half*half)%MOD;
    }
    public int countGoodNumbers(long n) {
        long odd=n/2;
        long even=n-odd;
        long evenWays=count(5,even);
        long oddWays=count(4,odd);
        return (int)((evenWays*oddWays)%MOD);
    }
}