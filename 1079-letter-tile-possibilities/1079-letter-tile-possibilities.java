class Solution {
    public int numTilePossibilities(String tiles) {
        char [] nums=tiles.toCharArray();
        Arrays.sort(nums);
        boolean [] used=new boolean[nums.length];
        return solve(nums,used);
    }
    public int solve(char [] nums, boolean [] used){
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(used[i]){
                continue;
            }
            if(i>0 && nums[i]==nums[i-1]&&!used[i-1]){
                continue;
            }
            used[i]=true;
            count++;
            count+=solve(nums,used);
            used[i]=false;
        }
        return count;
    }
}