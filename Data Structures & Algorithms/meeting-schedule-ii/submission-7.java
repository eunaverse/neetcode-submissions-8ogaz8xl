/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        intervals.sort((a,b)->a.start-b.start);
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(Interval interval: intervals){
            if(pq.isEmpty()){
                pq.offer(interval.end);
            }
            else{
                int end = pq.peek(); // earliest end time
                if(end <= interval.start){ // not overlapping
                    pq.poll();  //use the same room
                }
                pq.offer(interval.end);
            }
        }

        return pq.size();
    }
}
