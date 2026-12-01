class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        

        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);

        for(int i = 0; i < nums.length; i++) {

            //skip duplicates
            if(i > 0 && nums[i] == nums[i-1]) {
                continue;
            }

            //binary search
            int l = i + 1;
            int r = nums.length - 1;

            while(l < r) {
                int curr = nums[i] + nums[l] + nums[r];

                if(curr == 0) {
                    res.add(new ArrayList<>(List.of(nums[i], nums[l], nums[r])));
                    
                    l++;
                    while(l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
                }

                else if(curr < 0) {
                    l++;
                }
                
                else {
                    r--;
                }
            }

        }

        return res;
    }
}