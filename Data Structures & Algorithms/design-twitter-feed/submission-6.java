class Twitter {
    Map<Integer, Set<Integer>> followMap = new HashMap<>();
    Map<Integer, List<int[]>> tweetMap = new HashMap<>();
    int time = 0;

    public Twitter() {
        
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.computeIfAbsent(userId, ArrayList::new).add(new int[]{time++, tweetId});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a->-a[0]));
        followMap.computeIfAbsent(userId, HashSet::new).add(userId);

        for(int followeeId: followMap.get(userId)){
            if(tweetMap.containsKey(followeeId)){
                List<int[]> tweets = tweetMap.get(followeeId);
                int index = tweets.size()-1;
                int[] tweet = tweets.get(index);

                pq.offer(new int[]{tweet[0], tweet[1], followeeId, index});
            }
        }

        while(!pq.isEmpty() && res.size() < 10){
            int[] top = pq.poll();
            res.add(top[1]);
            int index = top[3];
            if(index > 0){
                int[] tweet = tweetMap.get(top[2]).get(index-1);
                pq.offer(new int[]{tweet[0], tweet[1], top[2], index-1});
            }
        }

        return res;

    }
    
    public void follow(int followerId, int followeeId) {
        followMap.computeIfAbsent(followerId, HashSet::new).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        followMap.computeIfPresent(followerId, (k,v)->{
            v.remove(followeeId);
            return v;
        });
    }
}
