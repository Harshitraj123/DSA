class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int satisfied=0;
        for(int i=0;i<customers.length;i++){
            if(grumpy[i]==0){
                satisfied+=customers[i];
            }
        }
        int extra=0;
        for(int i=0;i<minutes;i++){
            if(grumpy[i]==1){
                extra+=customers[i];
            }
        }
        int maxextra=extra;
        for(int i=minutes;i<customers.length;i++){
            int outgoing=i-minutes;
            if(grumpy[i]==1){
                extra+=customers[i];
            }
            if(grumpy[outgoing]==1){
                extra-=customers[outgoing];
            }
            maxextra=Math.max(extra,maxextra);
        }
        return satisfied+maxextra;
    }
}