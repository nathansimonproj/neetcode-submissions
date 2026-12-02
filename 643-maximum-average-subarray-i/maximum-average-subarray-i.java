class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        //create the first interval
        int l = 0;
        int r = 0;

        double curr = 0;
        while(r < k) {
            curr += nums[r];
            r++;
        }

        double max = curr;
        while(r < nums.length) {

            curr -= nums[l];
            curr += nums[r];

            l++;
            r++;

            max = Math.max(max, curr);
        }

        return max/k;


    }

    /*

        maximizing an avg == maximizing a sum

        maximize the sum

        return the avg

        might be easier w 2 ptrs

    */
}