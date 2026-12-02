class Solution {
    public int findMinArrowShots(int[][] points) {
        
        Arrays.sort(points, Comparator.comparingInt(x -> x[0])); //sort based on first point
        int arrows = 1;
        int currStart = points[0][0], currEnd = points[0][1];

        for(int i = 1; i < points.length; i++) {

            //overlaps
            int bStart = points[i][0], bEnd = points[i][1];
            if(bStart <= currEnd) {
                currStart = Math.max(currStart, bStart);
                currEnd = Math.min(currEnd, bEnd);
            }

            //non overlap
            else {
                currStart = bStart;
                currEnd = bEnd;
                arrows++;
            }

        }

        return arrows;

    }
}

//tc: o(nlogn) sc: o(n)

/*

    sort input by start time

    for all balloons
        if start time is <= curr end time
            create overlapped interval
        
        else
            increment arrows needed, start new interval
        
    return arrows


    not just overlapped intervals
    
    balloons need to share the same specific overlap position

    greedily search, keep track of overlap interval, shrink the overlap interval as you go

    how to check for overlap in an interval

    1, 2

    2, 3

    max(s1, s2) --> min(e1, e2)



*/