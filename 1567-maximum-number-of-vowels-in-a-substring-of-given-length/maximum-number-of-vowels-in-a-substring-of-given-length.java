class Solution {
    public int maxVowels(String s, int k) {
        

        int max = 0;
        int curr = 0;

        int l = 0;

        String vowels = "aeiou";

        for(int r = 0; r < k; r++) {
            if(vowels.indexOf(s.charAt(r)) != -1) {
                curr++;
            }
        }

        max = Math.max(max, curr);

        for(int r = k; r < s.length(); r++) {

            if(vowels.indexOf(s.charAt(l)) != -1) {
                curr--;
            }
            if(vowels.indexOf(s.charAt(r)) != -1) {
                curr++;
            }
            l++;
            max = Math.max(max, curr);
        }

        return max;
    }

}

/*

    sliding window

    fixed len of k = 3

*/