class Solution {
    public boolean isPossible(int m,int n, int k,int mid){
        int count=0;
        for(int i=1;i<=m;i++){
            count+=Math.min(n,mid/i);
        }
        return count>=k;
    }
    public int findKthNumber(int m, int n, int k) {
        int low=1;
        int high=m*n;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(m,n,k,mid)){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }return low;
    }
}