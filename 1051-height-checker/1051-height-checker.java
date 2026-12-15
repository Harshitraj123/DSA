class Solution {
    public int heightChecker(int[] heights) {
        int [] freq=new int [101];
        for(int i=0;i<heights.length;i++){
            freq[heights[i]]++;
        }
        int count=0;
        int index=0;
        for(int i=1;i<=100;i++){
            while(freq[i]>0){
                if(heights[index]!=i){
                    count++;
                }
                index++;
                freq[i]--;
            }
        }
        return count;
    }
}