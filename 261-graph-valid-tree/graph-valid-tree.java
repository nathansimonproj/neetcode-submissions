class Solution {

    private int components = 0;

    public boolean validTree(int n, int[][] edges) {
        
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Set<Integer> seen = new HashSet<>();
        for(int i = 0; i < n; i++) {
            adj.put(i, new ArrayList<>());
        }

        for(int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        if(dfs(0, -1, adj, seen) && components == n) {
            return true;
        }

        return false;
    }

    private boolean dfs(int node, int parent, Map<Integer, List<Integer>> adj, Set<Integer> seen) {

        if(seen.contains(node)) {
            return false;
        }

        seen.add(node);
        for(int n : adj.get(node)) {

            if(n != parent) {
                if(!dfs(n, node, adj, seen)) {
                    return false;
                }
            }

        }

        seen.remove(node);
        adj.put(node, new ArrayList<>());
        components++;

        return true;
    }
}

/*

    tree = acyclic ++ undirected

    cycle detection on an undirected graph

    create adj list

    for each node
        dfs
    

    dfs
        if seen && !parent
            return false
        
        add
        recurse on every except parent
        remove

        remove from map

*/