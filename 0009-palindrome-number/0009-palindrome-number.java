class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        long reversed=0;
        int orignal=x;
        while(x!=0){
            int lastdigit=x%10;
            reversed=reversed*10+lastdigit;
            x=x/10;
        }
        return reversed==orignal;
    }
}