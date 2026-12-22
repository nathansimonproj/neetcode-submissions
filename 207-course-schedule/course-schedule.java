class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        

        Map<Integer, List<Integer>> preMap = new HashMap<>();
        Set<Integer> seen = new HashSet<>();

        for(int i = 0; i < numCourses; i++) {
            preMap.put(i, new ArrayList<>());
        }

        for(int[] pair : prerequisites) {
            preMap.get(pair[0]).add(pair[1]);
        }

        for(int i = 0; i < numCourses; i++) {

            if(!dfs(i, preMap, seen)) {
                return false;
            }

        }

        return true;
    }

    private boolean dfs(int course, Map<Integer, List<Integer>> preMap, Set<Integer> seen) {

        if(seen.contains(course)) {
            return false;
        }

        seen.add(course);
        for(int pre : preMap.get(course)) {
            if(!dfs(pre, preMap, seen)) {
                return false;
            }
        }
        seen.remove(course);
        preMap.put(course, new ArrayList<>());

        return true;

    }
}

/*

    cycle detection

    represent courses as a graph --> adj list/map

    for each course
        try to finish each of its pre reqs, keep a running set of the path we're on rn, if we ever find a pre req that is already in the list --> cycle, return false

        once we mark a course as finished, we can empty its list, to avoid unnecessary/repeated recursion

    canFinish

    dfs on each course

*/