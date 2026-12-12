class Solution {
    public boolean isPossible(int [][] nums,int k,int mid){
        int n=nums.length;
        int count=0;
        int row=n-1;
        for(int col=0;col<n;col++){
            while(row>=0 && nums[row][col]>mid){
                row--;
            }
            count+=row+1;
        }
        return count>=k;
    }
    public int kthSmallest(int[][] matrix, int k) {
        int n=matrix.length;
        int low=matrix[0][0];
        int high=matrix[n-1][n-1];
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(matrix,k,mid)){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}