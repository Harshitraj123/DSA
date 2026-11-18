class Solution {
    private boolean solve(int row,int col,int index,char [][] board,String word){
        if(index==word.length()){
            return true;
        }
        if(row<0||col<0||row>=board.length||col>=board[0].length||board[row][col]!=word.charAt(index)){
            return false;
        }
        char ch=board[row][col];
        board[row][col]='#';
        boolean found=solve(row+1,col,index+1,board,word)||
                      solve(row-1,col,index+1,board,word)||
                      solve(row,col+1,index+1,board,word)||
                      solve(row,col-1,index+1,board,word);
        board[row][col]=ch;
        return found;
    }
    public boolean exist(char[][] board, String word) {
        int n=board.length;
        int m=board[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]==word.charAt(0)){
                    if(solve(i,j,0,board,word)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
}