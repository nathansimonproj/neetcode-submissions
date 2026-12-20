class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        int idx = 0;
        for(int i = 0; i < strs[0].length(); i++) {
            char target = strs[0].charAt(i);

            for(int j = 1; j < strs.length; j++) {

                if(idx >= strs[j].length() || strs[j].charAt(idx) != target) {
                    return strs[0].substring(0, idx);
                }
            }
            idx++;
        }

        return strs[0].substring(0, idx);
    }

    /*

        pick a base word
        keep a idx ptr

        check if the base.charAt(idx) == every other word
            yes --> increment

            no --> exit

        return sub string 0 , idx

    */
}