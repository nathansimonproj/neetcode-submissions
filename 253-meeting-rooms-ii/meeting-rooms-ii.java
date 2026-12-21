class Solution {
    public int minMeetingRooms(int[][] intervals) {
        
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]) );
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for(int[] i : intervals) {

            if(minHeap.isEmpty() || i[0] < minHeap.peek()) { //empty or start is less than earliest end
                minHeap.offer(i[1]);
            }

            else {
                minHeap.poll();
                minHeap.offer(i[1]);
            }
        }

        return minHeap.size();
    }

    /*

        still want to process in order of start times

        overlapping meeting --> add to a min heap, keyed on end times

        pseudocode
            sort the intervals by start time

            if pq is empty or curr start time <= the min end time (earliest free room)
                add to pq
            else (our current room starts after our earliest end time --> we can replace that room)
                pop 
                offer the new end time

        return size of heap



    */
}