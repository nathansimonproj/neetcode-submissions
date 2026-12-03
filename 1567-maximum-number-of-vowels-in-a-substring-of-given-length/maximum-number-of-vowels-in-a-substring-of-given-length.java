class Solution {
    public int maxVowels(String s, int k) {
        

        int max = 0;
        int curr = 0;

        int l = 0, r = 0;
        for(int i = 0; i < k; i++) {
            if(isVowel(s.charAt(i))) {
                curr++;
            }
        }

        max = Math.max(max, curr);

        for(int i = k; i < s.length(); i++) {

            if(isVowel(s.charAt(l))) {
                curr--;
            }
            if(isVowel(s.charAt(i))) {
                curr++;
            }
            l++;
            max = Math.max(max, curr);
        }

        return max;
    }

    private boolean isVowel(char c) {
        return "aeiou".indexOf(c) != -1;
    }
}

/*

    sliding window

    fixed len of k = 3

*/