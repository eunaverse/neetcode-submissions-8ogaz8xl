class Twitter {
    Map<Integer, Set<Integer>> followMap = new HashMap<>();
    Map<Integer, List<int[]>> tweetMap = new HashMap<>();
    int time = 0;

    public Twitter() {
        
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.computeIfAbsent(userId, ArrayList::new).add(new int[]{time++, tweetId});
        if(tweetMap.get(userId).size() > 10){
            tweetMap.get(userId).remove(0);
        }
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();

        // maxHeap: time이 클수록 우선순위가 높다.
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b)->b[0]-a[0]);

        followMap.computeIfAbsent(userId, HashSet::new).add(userId);

        if(followMap.get(userId).size() >= 10){
            PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b)->a[0]-b[0]);

            for(int followeeId: followMap.get(userId)){
            if(tweetMap.containsKey(followeeId)){
                List<int[]> tweets = tweetMap.get(followeeId);
                int index = tweets.size()-1;
                int[] tweet = tweets.get(index);

                minHeap.offer(new int[]{tweet[0], tweet[1], followeeId, index});
                if(minHeap.size() > 10){
                    minHeap.poll();
                }
            }
        }
        while(!minHeap.isEmpty()){
            int[] top = minHeap.poll();
            maxHeap.offer(new int[]{top[0], top[1],top[2],top[3]});
        }

    }
    else{
        for(int followeeId: followMap.get(userId)){
                    if(tweetMap.containsKey(followeeId)){
                        List<int[]> tweets = tweetMap.get(followeeId);
                        int index = tweets.size()-1;
                        int[] tweet = tweets.get(index);

                        maxHeap.offer(new int[]{tweet[0], tweet[1], followeeId, index});
                    }
                }
            }

        

        while(!maxHeap.isEmpty() && res.size() < 10){
            int[] top = maxHeap.poll();
            res.add(top[1]);
            int index = top[3];
            if(index > 0){
                int[] tweet = tweetMap.get(top[2]).get(index-1);
                maxHeap.offer(new int[]{tweet[0], tweet[1], top[2], index-1});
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
