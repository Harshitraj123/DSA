class Solution {
    public int count(int [] nums,int k){
        if(k<=0){
            return 0;
        }
        int left=0;
        int count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int right=0;right<nums.length;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            while(map.size()>k){
                int ch=nums[left];
                map.put(ch,map.get(ch)-1);
                if(map.get(ch)==0){
                    map.remove(ch);
                }
                left++;
            }
            count+=(right-left+1);
        }
        return count;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        return count(nums,k)-count(nums,k-1);
    }
}