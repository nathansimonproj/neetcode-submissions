class Solution {
    public String minWindow(String s, String t) {

        if(s == "" || t == "" || t.length() > s.length()) {
            return "";
        }
        

        //freqeuncy map of target string
        int[] target = new int[128];
        int[] substring = new int[128];

        int conditions = 0;
        for(int i = 0; i < t.length(); i++) {

            char c = t.charAt(i);
            if(target[c] == 0) {
                conditions++; //num of unique letters
            }
            target[c]++;
        }

        int l = 0, r = 0;
        int resL = -1, resR = -1;

        int minLen = Integer.MAX_VALUE;

        while(r < s.length()) {

            char c = s.charAt(r);
            if(target[c] != 0) {
                substring[c]++;

                if(substring[c] == target[c]) {
                    conditions--;
                }
            }

            while(conditions == 0) {

                if(r - l < minLen) {
                    resL = l;
                    resR = r;
                    minLen = r - l + 1;
                }

                //shrink l ptr
                char lChar = s.charAt(l);

                if(target[lChar] != 0) {
                    substring[lChar]--;

                    if(substring[lChar] < target[lChar]) {
                        conditions++;
                    }
                }

                l++; 
            }

            r++;
        }

        return minLen != Integer.MAX_VALUE ? s.substring(resL, resR + 1) : "";
    }
}

/*



    s, t

    shortest substring of s that contains every character of t

    freq map of s, t

    keep track of the conditions met

    two ptrs
        expand r

        while conditions met
            shrink l
    

    return substring resultL --> resultR

*/
