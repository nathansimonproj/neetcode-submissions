class Solution {
    public int findContentChildren(int[] g, int[] s) {
        
        if(g.length == 0 || s.length == 0) {
            return 0;
        }

        Arrays.sort(g);
        Arrays.sort(s);

        int cookie = s.length - 1;
        int ans = 0;

        for(int i = g.length - 1; i >= 0; i--) {

            if(cookie < 0) {
                break;
            }
            
            if(g[i] <= s[cookie]) {
                ans++;
                cookie--;
            }
        }

        return ans;
        
    }
}

/*

    assign the biggest cookie to the biggest greed factor

    if not possible, skip

    if possible, assign move on

    sort each array

    loop over greed array

*/