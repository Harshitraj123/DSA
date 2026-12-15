class Solution {
    public int minimumIndex(List<Integer> nums) {
        int n=nums.size();
        int dominant=0;
        int count=0;
        for(int num:nums){
            if(count==0){
                dominant=num;
            }
            if(num==dominant){
                count++;
            }
            else{
                count--;
            }
        }
        int totalcount=0;
        for(int num:nums){
            if(num==dominant){
                totalcount+=1;
            }
        }
        int leftcount=0;
        for(int i=0;i<n-1;i++){
            if(nums.get(i)==dominant){
                leftcount++;
            }
            int rightcount=totalcount-leftcount;
            int leftsize=i+1;
            int rightsize=n-i-1;
            if(leftcount>leftsize/2 && rightcount>rightsize/2){
                return i;
            }
        }
        return -1;
    }
}