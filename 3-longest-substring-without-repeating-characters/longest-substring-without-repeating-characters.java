class Solution {
    public int lengthOfLongestSubstring(String s) {

        if(s.isEmpty()) {
            return 0;
        }
        
        HashMap<Character, Integer> seen = new HashMap();

        int max = Integer.MIN_VALUE; 

        int l = 0, r = 0;

        while(r < s.length()) {

            char rChar = s.charAt(r);
            seen.put(rChar, seen.getOrDefault(rChar, 0) + 1);

            while(seen.get(rChar) > 1) {
                //shrink left pointer
                char lChar = s.charAt(l);
                seen.put(lChar, seen.get(lChar) - 1);
                l++;
            }
            
            //we have a valid window
            max = Math.max(r - l + 1, max);
            r++;
        }

        return max;
    }

    /*

        add r character

        while duplicates, shrink l character until no duplicates

    */
}