class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        Map<Character, Integer> mp = new HashMap<>();
        
        int l = 0;
        int r = 0;
        int max = -1;
        int curr = 0;


        while(r < s.length()) {

            char c = s.charAt(r);

            if(!mp.containsKey(c)) {
                mp.put(c, r);
                max = Math.max(max, r - l + 1);
                r++;
            }

            else {
                l = Math.max(l, mp.get(c) + 1);
                mp.put(c, r);
                max = Math.max(max, r - l + 1);
                r++;
            }
        }

        return max >= 0 ? max : 0;
        
    }
}

/*

    iterate char by char

    2 cases
        unseen
            add to hashmap
                char --> idx
        seen
            that streak ends
                new streak from map lookup + 1
                add new one 

*/