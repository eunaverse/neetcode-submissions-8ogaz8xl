class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> cnt = new HashMap<>();
        for(char task: tasks){
            cnt.merge(task, 1, Integer::sum);
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for(int val: cnt.values()){
            maxHeap.offer(val);
        }

        int time = 0;
        Queue<int[]> q = new LinkedList<>();

        while(!q.isEmpty() || !maxHeap.isEmpty()){
            time++;
            if(maxHeap.isEmpty()){
                time = q.peek()[1];
            }else{
                int count = maxHeap.poll() - 1;
                if(count>0){
                    q.add(new int[]{count, time+n});
                }
            }
            if(!q.isEmpty() && q.peek()[1] == time){
                maxHeap.offer(q.poll()[0]);
            }

        }
        return time;
        
    }

}
