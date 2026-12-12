class Solution {
    public boolean isPossible(int [][] squares,double mid,double totalArea){
        double areaBelow=0;
        for(int i=0;i<squares.length;i++){
            double y=squares[i][1];
            double l=squares[i][2];
            if(mid>=y+l){
                areaBelow+=l*l;
            }
            else if(mid>y){
                areaBelow+=(mid-y)*l;
            }
        }
        return areaBelow>=totalArea/2;
    }
    public double separateSquares(int[][] squares) {
        double low=squares[0][1];
        double high=0;
        double totalArea=0;
        for(int i=0;i<squares.length;i++){
            double y=squares[i][1];
            double l=squares[i][2];
            low=Math.min(low,y);
            high=Math.max(high,y+l);
            totalArea+=l*l;
        }
        while(high-low>=1e-6){
            double mid=low+(high-low)/2;
            if(isPossible(squares,mid,totalArea)){
                high=mid;
            }
            else{
                low=mid;
            }
        }
        return high;
    }
}