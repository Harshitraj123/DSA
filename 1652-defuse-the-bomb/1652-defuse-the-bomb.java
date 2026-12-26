class Solution {
    public int[] decrypt(int[] code, int k) {
        int n=code.length;
        int [] ans=new int[n];
        if(k==0){
            return ans;
        }
        int size=Math.abs(k);
        int start=k>0?1:n+k;
        int sum=0;
        for(int i=0;i<size;i++){
            sum+=code[(start+i)%n];
        }
        for(int i=0;i<n;i++){
            ans[i]=sum;    
            sum-=code[start%n];
            sum+=code[(start+size)%n];
            start++;
        }
        return ans;
    }
}