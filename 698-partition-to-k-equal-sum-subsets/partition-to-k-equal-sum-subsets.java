
class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        if (sum % k != 0) {
            return false;
        }

        int target = sum / k;

        for (int num : nums) {
            if (num > target) {
                return false;
            }
        }

        int size = 1 << n;
        int[] dp = new int[size];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 &&
                    dp[mask] + nums[i] <= target) {

                    int nextMask = mask | (1 << i);

                    dp[nextMask] = (dp[mask] + nums[i]) % target;
                }
            }
        }

        return dp[size - 1] == 0;
    }
}
