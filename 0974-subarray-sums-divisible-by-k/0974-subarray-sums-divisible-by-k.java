class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int count=0;
        int presum=0;
        for(int i=0;i<nums.length;i++){
            presum+=nums[i];
            int required=((presum%k)+k)%k;
            count+=map.getOrDefault(required,0);
            map.put(required,map.getOrDefault(required,0)+1);
        }
        return count;
    }
}