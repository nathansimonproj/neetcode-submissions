class Solution {
    public int[][] merge(int[][] intervals) {
        
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        int currStart = -1, currEnd = -1;
        List<int[]> merged = new ArrayList<>();

        for(int[] curr : intervals) {

            //first
            if(merged.size() == 0) {
                currStart = curr[0];
                currEnd = curr[1];

                merged.add(new int[] { currStart, currEnd} );
            }

            //overlaps
            else if(curr[0] <= currEnd) {

                if(curr[1] > currEnd) {
                    currEnd = curr[1];
                    merged.get(merged.size() - 1)[1] = currEnd;
                }
                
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