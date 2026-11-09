class Solution {
    public String minWindow(String s, String t) {
        int n=s.length();
        int m=t.length();
        int [] hash=new int[256];
        int left=0;
        int right=0;
        int minlen=Integer.MAX_VALUE;
        int sindex=-1;
        int count=0;
        for(int i=0;i<m;i++){
            hash[t.charAt(i)]++;
        }
        while(right<n){
            if(hash[s.charAt(right)]>0){
                count++;
            }
            hash[s.charAt(right)]--;
            while(count==m){
                if(right-left+1<minlen){
                    minlen=right-left+1;
                    sindex=left;
                }
                hash[s.charAt(left)]++;
                if(hash[s.charAt(left)]>0){
                    count--;
                }
                left++;
            }
            right++;
        }
        return sindex==-1?"":s.substring(sindex,sindex+minlen);
    }
}