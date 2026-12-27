class Solution {
    public int largestAltitude(int[] gain) {
        int altitude=0;
        int highest=0;
        for(int num:gain){
            altitude+=num;
            highest=Math.max(highest,altitude);
        }
        return highest;
    }
}