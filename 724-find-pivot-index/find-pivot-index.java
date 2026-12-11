class Solution {
    public int pivotIndex(int[] nums) {
        
        int[] prefix = new int[nums.length];

        int pre = 0;
        for(int i = 0; i < nums.length; i++) {
            prefix[i] = pre;
            pre += nums[i];
        }

        int[] suffix = new int[nums.length];
        int suf = 0;
        for(int i = nums.length - 1; i >= 0; i--) {
            suffix[i] = suf;
            suf += nums[i];
        }

        for(int i = 0; i < nums.length; i++) {
            if(prefix[i] == suffix[i]) {
                return i;
            }
        }

        return -1;
    }

    /*

        two pass o(n)

            calculate the running sum l to r

            calculat the running sum r to l

            loop two ptrs return when theyre equal

    */
}