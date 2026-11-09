class Solution {
    public int lengthOfLongestSubstring(String s) {
        int [] hash=new int[256];
        for(int i=0;i<256;i++){
            hash[i]=-1;
        }
        int n=s.length();
        int left=0;
        int right=0;
        int maxlen=0;
        while(right<n){
            char ch=s.charAt(right);
            if(hash[ch]!=-1){
                if(hash[ch]>=left){
                    left=hash[ch]+1;
                }
            }
            int len=right-left+1;
            maxlen=Math.max(len,maxlen);
            hash[ch]=right;
            right++;
        }
        return maxlen;
    }
}