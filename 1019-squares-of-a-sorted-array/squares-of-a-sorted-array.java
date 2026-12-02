class Solution {
    public int[] sortedSquares(int[] nums) {
        

        int l = 0;
        int r = nums.length - 1;
        int[] res = new int[nums.length];

        int i = nums.length - 1;
        while(l <= r) {
            
            if(Math.abs(nums[l]) >= Math.abs(nums[r])) {
                res[i] = nums[l] * nums[l];
                l++;
            }

            else {
                res[i] = nums[r] * nums[r];
                r--;
            }

            i--;
        }

        return res;
    }

    /*

        sqaures are the greatest on each side of the array

        since neg and pos squared only influenced by mag(num)

        two ptr

            most pos

            most neg

            take the sqaure of each

            fill from the back

            square --> compare --> decrement --> compare --> until all used

    */
}