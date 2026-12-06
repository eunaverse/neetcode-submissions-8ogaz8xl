class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adj = new HashMap<>();

        for(List<String> ticket: tickets){
            adj.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>()).offer(ticket.get(1));
        }

        List<String> res = new ArrayList<>();
        dfs(adj, "JFK", res);
        Collections.reverse(res);
        return res;

    }

    private void dfs(Map<String, PriorityQueue<String>> adj, String src, List<String> res){
        PriorityQueue<String> que = adj.get(src);
        while(que != null && !que.isEmpty()){
            String dst = que.poll();
            dfs(adj, dst, res);
        }

        res.add(src);
        
    }
                     


}
