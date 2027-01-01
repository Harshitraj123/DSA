import java.util.*;

class Solution {
    public boolean solve(int[] nums, int k, int sum, int target,
                         int mask, Boolean[] dp) {
        if(k == 1){
            return true;
        }

        if(sum == 0){
            return solve(nums, k-1, target, target, mask, dp);
        }

        if(dp[mask] != null){
            return dp[mask];
        }

        for(int i=nums.length-1; i>=0; i--){
            if((mask & (1 << i)) != 0 || nums[i] > sum){
                continue;
            }

            boolean pick = solve(nums, k, sum-nums[i], target,
                                 mask | (1 << i), dp);

            if(pick){
                return dp[mask] = true;
            }

            if(sum == target || nums[i] == sum){
                break;
            }

            while(i > 0 && nums[i] == nums[i-1]){
                i--;
            }
        }

        return dp[mask] = false;
    }

    public boolean canPartitionKSubsets(int[] nums, int k) {
        int total = 0;

        for(int num : nums){
            total += num;
        }

        if(total%k != 0 || k > nums.length){
            return false;
        }

        int target = total/k;
        Arrays.sort(nums);

        if(nums[nums.length-1] > target){
            return false;
        }

        Boolean[] dp = new Boolean[1 << nums.length];

        return solve(nums, k, target, target, 0, dp);
    }
}