class Solution {
    public int combinationSum4(int[] nums, int target) {
        List<Integer> curr = new ArrayList<>();
        Integer[][] dp = new Integer[nums.length][target+1];

        return solve(nums, 0, target, curr, dp);
    }

    public int solve(int[] nums, int index, int target,
                     List<Integer> curr, Integer[][] dp){

        if(target == 0){
            return 1;
        }

        if(index == nums.length || target < 0){
            return 0;
        }

        if(dp[index][target] != null){
            return dp[index][target];
        }

        curr.add(nums[index]);

        int pick = solve(nums, 0, target-nums[index], curr, dp);

        curr.remove(curr.size()-1);

        int notPick = solve(nums, index+1, target, curr, dp);

        return dp[index][target] = pick + notPick;
    }
}