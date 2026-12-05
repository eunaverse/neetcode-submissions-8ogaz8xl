class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int[][] result = new int[intervals.length + 1][];
        int idx = 0;
        /*
        intervals[i][0]< - >intervals[i][1] - 1
        newInterval[1] < intervals[i][0] : Non overlapping
        newInterval[0] > intervals[i][1] : Non overlapping
        */
        for(int i = 0;i<intervals.length;i++){
            if(newInterval[0] > intervals[i][1]) {
                result[idx++] = intervals[i];
                continue;
            }
            if(newInterval[1] < intervals[i][0]){
                result[idx++] = newInterval;
                newInterval = intervals[i];
                continue;
            }

            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);

        }
        result[idx++] = newInterval;
        return Arrays.copyOf(result, idx);
    }
}
