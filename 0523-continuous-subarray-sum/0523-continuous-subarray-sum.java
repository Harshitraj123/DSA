class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Long,Integer> map=new HashMap<>();
        long sum=0;
        map.put(0L,-1);
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            long remaining;
            if(k==0){
                remaining=sum;
            }
            else{
                remaining=sum%Math.abs((long)k);
            }
            if(map.containsKey(remaining)){
                int len=i-map.get(remaining);
                if(len>=2){
                    return true;
                }
            }
            else{
                map.put(remaining,i);
            }
        }
        return false;
    }
}