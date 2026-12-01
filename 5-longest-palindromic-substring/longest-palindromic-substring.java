class Solution {
    public String longestPalindrome(String s) {
        

        int resL = 0;
        int resR = 0;

        int max = -1;

        /*

            loop over each char

            try substring from there

        */

        for(int i = 0; i < s.length(); i++) {

            //odd
            int l = i - 1;
            int r = i + 1;
            while(l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if(r - l + 1 > max) {
                    max = r - l + 1;
                    resL = l;
                    resR = r;
                }

                l--;
                r++;
            }

            //even
            l = i;
            r = i + 1;
            while(l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if(r - l + 1 > max) {
                    max = r - l + 1;
                    resL = l;
                    resR = r;
                }

                l--;
                r++;
            }
        }

        return s.substring(resL, resR + 1);
    }
}