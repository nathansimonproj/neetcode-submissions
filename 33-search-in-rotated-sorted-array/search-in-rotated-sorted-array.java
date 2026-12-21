class Solution {
    public int search(int[] nums, int target) {
        

        return modifiedBinary(nums, target, 0, nums.length - 1);

    }

    private int modifiedBinary(int[] nums, int target, int l, int r) {

        if(l > r) {
            return -1;
        }

        int mid = l + (r - l)/2;
        
        if(nums[mid] == target) {
            return mid;
        }

        if(nums[l] <= nums[mid]) {
            //left side sorted

            if(target <= nums[mid] && target >= nums[l]) {
                return modifiedBinary(nums, target, l, mid - 1);
            }

            return modifiedBinary(nums, target, mid + 1, r);

        }

        else {
            //right side sorted
            if(target >= nums[mid] && target <= nums[r]) {
                return modifiedBinary(nums, target, mid + 1, r);
            }

            return modifiedBinary(nums, target, l, mid - 1);

        }
    }
}

/*

    divide, one half sorted, other half not sorted

*/