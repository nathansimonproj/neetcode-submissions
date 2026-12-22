class Solution {
    public int rob(int[] nums) {
        
        if(nums.length == 0) {
            return 0;
        }

        if(nums.length == 1) {
            return nums[0];
        }

        return Math.max(hr1(nums, 0, nums.length - 1), hr1(nums, 1, nums.length));
    }


    private int hr1(int[] nums, int l, int r) {

        if(r - l == 1) {
            return nums[l];
        }


        int len = r - l;
        int[] dp = new int[r - l];
        dp[0] = nums[l];
        dp[1] = Math.max(nums[l], nums[l + 1]);

        for(int i = 2; l + i < r; i++) {
            dp[i] = Math.max(dp[i - 1], nums[l + i] + dp[i - 2]);
        }

        return dp[dp.length - 1];
    }
}