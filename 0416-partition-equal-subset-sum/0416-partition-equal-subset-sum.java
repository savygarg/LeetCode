class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int arr : nums){
            sum += arr;
        }
        if(sum % 2 != 0){
            return false;
        }
        int target = sum/2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for(int arr: nums){
            for(int j = target; j >= arr;j--){
                dp[j] = dp[j] || dp[j - arr];

            }
        }
        return dp[target];
    }
}