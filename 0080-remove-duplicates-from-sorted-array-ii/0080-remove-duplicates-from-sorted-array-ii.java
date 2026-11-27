class Solution {
    public int removeDuplicates(int[] nums) {
        int i=0;
        int pointer=0;
        for(int j=0;j<nums.length;j++){
            if(j==0 || nums[j]!=nums[j-1]){
                pointer=1;
            }
            else{
                pointer++;
            }
            if(pointer<=2){
                nums[i]=nums[j];
                i++;
            }
        }
        return i;
    }
}