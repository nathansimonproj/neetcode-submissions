class Solution {
    public int longestSubarray(int[] nums) {
        
        int l = 0, r = 0;
        int flips = 0;

        int max = 0;

        while(r < nums.length) {

            if(nums[r] == 1) {
                //j check max
            }

            if(nums[r] == 0) {
                flips++;

                while(flips > 1 && l <= r) {

                    if(nums[l] == 0) {
                        flips--;
                    }
                    l++;

                }
            }

            max = Math.max(max, r - l);
            r++;

        }

        return max;
    }
}

/*

    count flips, but only one flip

    case
        1 --> extend --> compare

        0 --> increment flips --> if more than 1 --> push l ptr until flips == 1

*/