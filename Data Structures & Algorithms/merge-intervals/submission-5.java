class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        int[][] result = new int[intervals.length][2];
        int idx = 0;
        int[] newInterval = new int[2];
        newInterval = intervals[0];
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0] > newInterval[1]){
                result[idx++] = newInterval;
                newInterval = intervals[i];
            }
            else{
                newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
            }

        }

        result[idx++] = newInterval;
        return Arrays.copyOfRange(result, 0, idx);
    }
}
