class Solution {
    public boolean checkZeroOnes(String s) {
        int countOne=0;
        int countZeros=0;
        int timesOne=0;
        int timesZeros=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                timesOne++;
                timesZeros=0;
                countOne=Math.max(timesOne,countOne);
            }
            else{
                timesZeros++;
                timesOne=0;
                countZeros=Math.max(timesZeros,countZeros);
            }
        }
        return countOne>countZeros;
    }
}