class Solution {
    public int minStartValue(int[] nums) {
        int minisum=0;
        int sum=0;
        for(int num:nums){
            sum+=num;
            minisum=Math.min(minisum,sum);
        }
        return 1-minisum;
    }
}