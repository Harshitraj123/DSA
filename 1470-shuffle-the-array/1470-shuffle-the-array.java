class Solution {
    public int[] shuffle(int[] nums, int n) {
        int [] ans=new int[nums.length];
        int index=0;
        int left=0;
        int mid=n;
        for(int i=0;i<n;i++){
            ans[index++]=nums[left++];
            ans[index++]=nums[mid++];
            
        }
        return ans;
    }
}