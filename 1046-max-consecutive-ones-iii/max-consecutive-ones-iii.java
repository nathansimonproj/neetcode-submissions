class Solution {
    public int longestOnes(int[] nums, int k) {
        
        int l = 0;
        int r = 0;

        int max = 0;
        int flips = 0;

        while(r < nums.length) {

            if(nums[r] == 0) {
                flips++;
                while(flips > k) {

                    if(nums[l] == 0) {
                        flips--;
                    }
                    l++;
                }
            }

            max = Math.max(max, r - l + 1);
            r++;
        }

        return max;
    }
}

/*

    increment, keep track of flips, by def since binary if under k flips, then is a streak

    two ptr sliding window

    cases
        1 --> recompute max

        0
            check flips
                <= k --> recompute max

                > k --> slide l until valid flips --> recompute max

    
    simplification

        if 0
            increment flips
            if flips > k
                slide until valid flips

        recompute max
        increment r

*/