class Solution {
    public int threeSumClosest(int[] nums, int target) {
        
        int diff = Integer.MAX_VALUE;
        int ans = 0;

        Arrays.sort(nums);

        for(int i = 0; i < nums.length; i++) {

            int l = i + 1;
            int r = nums.length - 1;

            while(l < r) {

                int curr = nums[i] + nums[l] + nums[r];

                if(Math.abs(target - curr) < diff) {
                    diff = Math.abs(target - curr);
                    ans = curr;
                }

                if(curr == target) {
                    return target;
                }

                else if(curr < target) {
                    l++;
                }

                else {
                    r--;
                }
            }
        }

        return ans;
    }
}

/*

    normal 3sum, keep check of closest

*/