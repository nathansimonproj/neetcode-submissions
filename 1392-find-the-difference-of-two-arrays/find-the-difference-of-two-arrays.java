class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        

        List<List<Integer>> answer = new ArrayList<>();

        Set<Integer> s1 = new HashSet<>();
        for(int i : nums1) {
            s1.add(i);
        }
        
        Set<Integer> s2 = new HashSet<>();
        for(int i : nums2) {
            s2.add(i);
        }

        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();

        for(int i : s1) {
            if(!s2.contains(i)) {
                l1.add(i);
            }
        }
        
        for(int i : s2) {
            if(!s1.contains(i)) {
                l2.add(i);
            }
        }

        answer.add(l1);
        answer.add(l2);

        return answer;

    }
}

/*

    loop through each num and check in the other

    = O(n^2) O(1)

    vs

    add to a set

    loop through and check in the other

    = O(n) O(n)    

*/