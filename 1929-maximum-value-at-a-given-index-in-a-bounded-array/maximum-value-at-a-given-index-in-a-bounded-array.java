class Solution {
    public int maxValue(int n, int index, int maxSum) {
        

        //peak sits between 1 and maxSum binary search on that range
        int l = 1;
        int h = maxSum;

        int peak = 0;

        while(l <= h) {

            int mid = l + (h - l)/2;

            long minCost = minCost(mid, index, n);

            if(minCost == maxSum) {
                return mid;
            }

            else if(minCost < maxSum) {
                peak = mid;
                l = mid + 1;
            }

            else {
                h = mid - 1;
            }
        }

        return peak;


    }

    private long minCost(long peak, int idx, int n) {
        return peak + sideSum(peak, idx) + sideSum(peak, n - idx - 1);
    }

    private long sideSum(long v, long len) {
        if (len <= v - 1) return ((v - 1) + (v - len)) * len / 2;
        return (v - 1) * v / 2 + (len - (v - 1));
    }
}

/*
    n, idx, maxSum

    nums.length = n
    0 <= nums[i] < n
    abs(nums[i] - nums[i + 1]) <= 1


    create array, nums[idx] is maximized

    sum <= maxSum



    is there a way to pick the max num

    for any max num at an index

    its lowest sum == # of left positions + # of right positions  pyramid order
*/