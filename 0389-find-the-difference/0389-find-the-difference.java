class Solution {
    public char findTheDifference(String s, String t) {
        int xorr=0;
        for(int i=0;i<s.length();i++){
            xorr=xorr^s.charAt(i);
        }
        for(int i=0;i<t.length();i++){
            xorr=xorr^t.charAt(i);
        }
        return (char)xorr;
    }
}