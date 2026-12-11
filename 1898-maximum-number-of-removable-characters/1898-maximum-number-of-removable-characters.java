class Solution {
    public boolean isPossible(String s , String p ,int [] removable,int mid){
        boolean [] removed=new boolean[s.length()];
        for(int i=0;i<mid;i++){
            removed[removable[i]]=true;
        }
        int count=0;
        for(int i=0;i<s.length();i++){
            if(!removed[i] && s.charAt(i)==p.charAt(count)){
                count++;
            }
            if(count==p.length()){
                return true;
            }
        }
        return false;
    }
    public int maximumRemovals(String s, String p, int[] removable) {
        int low=0;
        int high=removable.length;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(s,p,removable,mid)){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return high;
    }
}