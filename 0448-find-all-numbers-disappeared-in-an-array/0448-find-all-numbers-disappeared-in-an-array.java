class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        Arrays.sort(nums);
        int missing=1;
        for(int num:nums){
            while(missing<num){
                ans.add(missing);
                missing++;
            }
            if(missing==num){
                missing++;
            }
        }
        while(missing<=nums.length){
            ans.add(missing);
            missing++;
        }
        return ans;
    }
}