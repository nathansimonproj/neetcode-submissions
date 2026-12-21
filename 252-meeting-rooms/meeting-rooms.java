class Solution {
    public boolean canAttendMeetings(int[][] intervals) {
        
        if(intervals.length == 0) {
            return true;
        }

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0])); //ascending order

        int currEnd = intervals[0][1];
        for(int i = 1; i < intervals.length; i++) {

            if(intervals[i][0] < currEnd) {
                return false;
            }

            currEnd = intervals[i][1];
        }
        
        return true;
    }


    /*

        person can attend all if no meetings overlap

        any end time is < the next start time
            false

        sort by start times

        process that way

        person is currently in the first meeting by start time
            iterate through all meetings, keep track of the current end time
            check if the start of hte next meeting is less than the current end time
                yes --> return false
                no --> update end time and continue

        return true

    */
}