class Solution {
    public char findKthBit(int n, int k) {
        if(n==1){
            return '0';
        }
        int length=(int)Math.pow(2,n)-1;
        int mid=(length+1)/2;
        if(k<mid){
            return findKthBit(n-1,k);
        }
        else if(k==mid){
            return '1';
        }
        else{
            char ans=findKthBit(n-1,2*mid-k);
            return ans=='0'?'1':'0';
        }
    }
}