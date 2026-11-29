class Solution {
    public void wiggleSort(int[] nums) {
        Arrays.sort(nums);
        int [] ans=nums.clone();
        int n=nums.length;
        int left=((n+1)/2)-1;
        int right=n-1;
        int index=0;
        for(int i=0;i<n;i++){
            if(i%2==0){
                nums[i]=ans[left--];
            }
            else{
                nums[i]=ans[right--];
            }
        }
    }
}