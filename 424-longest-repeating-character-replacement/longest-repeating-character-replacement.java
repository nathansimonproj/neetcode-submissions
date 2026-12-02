class Solution {
    public int characterReplacement(String s, int k) {
        
        int[] count = new int[26];
        int l = 0;
        int r = 0;

        int max = 0;
        int maxChar = 0;

        while(r < s.length()) {

            //increment char
            char c = s.charAt(r);
            count[c - 'A']++;

            maxChar = Math.max(maxChar, count[c - 'A']);

            //valid set --> check len against max
            if((r - l + 1) - maxChar <= k) {
                max = Math.max(max, r - l + 1);
            }
            
            //invalid set --> shrink l until valid set
            while((r - l + 1) - maxChar > k) {

                c = s.charAt(l);
                count[c - 'A']--;
                l++;

                for(int i : count) {
                    maxChar = Math.max(maxChar, i);
                }

            }

            max = Math.max(max, r - l + 1);
            r++;
            
        }

        return max;
    }
}

/*

    keep track of current set

    loop through the counts, if len - count[max] <= k --> compare w max

    return max

*/