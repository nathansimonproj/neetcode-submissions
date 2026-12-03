class Solution {
    public int maxVowels(String s, int k) {
        

        int max = 0;
        int curr = 0;

        int l = 0;

        Set<Character> vowels = new HashSet<>( Set.of('a', 'e', 'i', 'o', 'u') );

        for(int r = 0; r < k; r++) {
            if(vowels.contains(s.charAt(r))) {
                curr++;
            }
        }

        max = Math.max(max, curr);
        if(max == k) {
            return k;
        }

        for(int r = k; r < s.length(); r++) {

            if(vowels.contains(s.charAt(l))) {
                curr--;
            }
            if(vowels.contains(s.charAt(r))) {
                curr++;
            }
            l++;
            max = Math.max(max, curr);
            if(max == k) {
                return k;
            }
        }

        return max;
    }

}

/*

    sliding window

    fixed len of k = 3

*/