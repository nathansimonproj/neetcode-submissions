class Solution {
    public String minWindow(String s, String t) {
        

        if(t.length() > s.length() || s.length() == 0 || t.length() == 0) {
            return "";
        }
        //inializing our maps
        Map<Character, Integer> tMap = new HashMap<>();
        Map<Character, Integer> sub = new HashMap<>();

        //populating our map
        for(int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            tMap.put(c, tMap.getOrDefault(c, 0) + 1);
        }


        //initializing our final and ptrs
        int resL = -1;
        int resR = -1;

        int l = 0;
        int r = 0;

        //number of conditions to be met
        int conditions = tMap.size();

        while(r < s.length()) {

            //add the curr thing
            char curr = s.charAt(r);
            sub.put(curr, sub.getOrDefault(curr, 0) + 1);
            if(tMap.containsKey(curr) && sub.get(curr).equals(tMap.get(curr))) {
                conditions--;
            }

            //while conditions met, shrink left side
            while(conditions == 0) {
                //remove left side
                if((resL == -1 && resR == -1) || r - l < resR - resL) {
                    resL = l;
                    resR = r;
                }

                char lChar = s.charAt(l);
                sub.put(lChar, sub.get(lChar) - 1);
                if(tMap.containsKey(lChar) && sub.get(lChar) < tMap.get(lChar)) {
                    conditions++;
                }

                l++;
            }

            r++;
        }

        return (resL != -1 && resR != -1) ? s.substring(resL, resR + 1) : "";
    }


    /*

        create the target map, create the substring map

        O(n) check for each character
        
        keep track of the number of conditions met, whenevr equal --> check

        expand
            increment/decrement conditions

            shrink until conditions no longer met

    */
}