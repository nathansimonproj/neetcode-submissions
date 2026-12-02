class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        if(s1.length() > s2.length()) {
            return false;
        }

        Map<Character, Integer> mp = new HashMap<>();
        for(int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);

            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }

        //freq map created
        int seen = 0;
        int l = 0;
        int r = 0;

        while(r < s2.length()) {

            char c = s2.charAt(r);

            if(mp.containsKey(c)) {

                mp.put(c, mp.get(c) - 1);
                seen++;

                while(mp.get(c) < 0) {
                    
                    char nc = s2.charAt(l);
                    if(mp.containsKey(nc)) {
                        seen--;
                        mp.put(nc, mp.get(nc) + 1);
                    }
                    l++;
                }

                if(seen == s1.length()) {
                    return true;
                }

            }

            else {
                //jump both ptrs

                while(l <= r) {

                    char nc = s2.charAt(l);
                    if(mp.containsKey(nc)) {
                        seen--;
                        mp.put(nc, mp.get(nc) + 1);
                    }
                    l++;
                }
            }

            r++;
        }
        
        return false;


    }
}

/*

    cases
        char in s1
            decrement count
            if(<0)
                increment l until l in s1 and count == 0
                increment seen accordingly
            if >= 0
                check seen
        
        char not in s1 --> no sequence starts from there --> start a new window l --> r+1, r --> r+1


*/