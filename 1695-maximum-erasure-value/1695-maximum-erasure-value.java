class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int left=0;
        int sum=0;
        int maxsum=0;
        for(int right=0;right<nums.length;right++){
            int incoming=nums[right];
            while(set.contains(incoming)){
                int outgoing=nums[left];
                set.remove(outgoing);
                sum-=outgoing;
                left++;
            }
            set.add(incoming);
            sum+=incoming;
            maxsum=Math.max(sum,maxsum);
        }
        return maxsum;
    }
}