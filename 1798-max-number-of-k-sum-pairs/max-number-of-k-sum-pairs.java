class Solution {
    public int maxOperations(int[] nums, int k) {
        
        int ans = 0;
        int l = 0;
        int r = nums.length - 1;

        Arrays.sort(nums);

        while(l < r) {

            int curr = nums[l] + nums[r];

            if(curr == k) {
                ans++;
                l++;
                r--;
            }

            else if(curr < k) {
                l++;
            }

            else {
                r--;
            }

        }

        return ans;
    }
}

/*

    basically finding all the numbers that can be added tg and removed from nums

    sort nums --> nlogn

    two pointer --> come inwards

    if equal increment

*/