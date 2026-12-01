class Solution {
    public int maxArea(int[] height) {
        
        int l = 0;
        int r = height.length - 1;

        int max = 0;

        while(l < r) {

            int curr = Math.min(height[l], height[r]) * (r - l);
            max = Math.max(max, curr);

            if(height[l] <= height[r]) {
                l++;
            }
            else {
                r--;
            }
        }

        return max;
    }
}

/*

    start w widest

    water at each point == Math.min(l, r) * (r - l)

    at each point, decreement the lesser bar

*/