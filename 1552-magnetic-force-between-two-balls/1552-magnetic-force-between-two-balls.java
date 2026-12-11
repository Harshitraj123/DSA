class Solution {
    public boolean canWePlace(int [] position,int m,int dist){
        int balls=1;
        int prev=position[0];
        for(int i=1;i<position.length;i++){
            if(position[i]-prev>=dist){
                balls++;
                prev=position[i];
            }
            if(balls>=m){
                return true;
            }
        }
        return false;
    }
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int low=1;
        int high=position[position.length-1]-position[0];
        int distance=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(canWePlace(position,m,mid)){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return high;
    }
}