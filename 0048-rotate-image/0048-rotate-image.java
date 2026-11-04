class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for(int i=0;i<n;i++){
            reverseRow(matrix[i]);
        }    
    }
    private void reverseRow(int[] row){
        int st=0;
        int end=row.length-1;
        while(st<end){
            int temp=row[st];
            row[st]=row[end];
            row[end]=temp;
            st++;
            end--;
        }
    }
}