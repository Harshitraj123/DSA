class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int left=0;
        int maxlen=0;
        for(int right=0;right<nums.length;right++){
            int incoming=nums[right];
            map.put(incoming,map.getOrDefault(incoming,0)+1);
            while(map.get(incoming)>k){
                int outgoing=nums[left];
                map.put(outgoing,map.get(outgoing)-1);
                left++;
            }
            maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}