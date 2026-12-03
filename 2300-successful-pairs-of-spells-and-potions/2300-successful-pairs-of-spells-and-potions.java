class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int [] ans=new int [spells.length];
        int n=potions.length;
        for(int i=0;i<spells.length;i++){
            int low=0;
            int high=n;
            while(low<high){
                int mid=low+(high-low)/2;
                if((long)spells[i]*potions[mid]<success){
                    low=mid+1;
                }
                else{
                    high=mid;
                }
            }
            ans[i]=n-low;
        }
        return ans;
    }
}