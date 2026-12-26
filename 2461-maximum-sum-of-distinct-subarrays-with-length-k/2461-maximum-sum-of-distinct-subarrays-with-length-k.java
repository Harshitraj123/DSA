class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        long sum=0;
        long maxsum=0;
        for(int i=0;i<nums.length;i++){
            int incoming=nums[i];
            sum+=incoming;
            map.put(incoming,map.getOrDefault(incoming,0)+1);
            if(i>=k){
                int outgoing=nums[i-k];
                sum-=outgoing;
                int remaining=map.get(outgoing)-1;
                if(remaining==0){
                    map.remove(outgoing);
                }
                else{
                    map.put(outgoing,remaining);
                }
            }
            if(map.size()==k){
                maxsum=Math.max(maxsum,sum);
            }
        }
        return maxsum;
    }
}