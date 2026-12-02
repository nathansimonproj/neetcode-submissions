class Solution {
    public int[][] merge(int[][] intervals) {
        
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0])); //nlogn

        int currStart = -1, currEnd = -1; //1
        List<int[]> merged = new ArrayList<>(); //n

        for(int[] curr : intervals) { //n

            //first
            if(merged.size() == 0) {
                currStart = curr[0];
                currEnd = curr[1];

                merged.add(new int[] { currStart, currEnd} );
            }

            //overlaps
            else if(curr[0] <= currEnd) {

                currEnd = Math.max(currEnd, curr[1]);
                merged.get(merged.size() - 1)[1] = currEnd;
                
            }

            //no overlap
            else {
                currStart = curr[0];
                currEnd = curr[1];
                merged.add(new int[] {currStart, currEnd} );
            }

        }

        int[][] res = new int[merged.size()][2];
        for(int i = 0; i < merged.size(); i++) {
            res[i] = merged.get(i);
        }

        return res;
    }
}