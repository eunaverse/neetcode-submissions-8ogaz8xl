class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> a[0]-b[0]);
        int[] newInterval = intervals[0];

        List<int[]> result = new ArrayList<>();

        for(int i=1;i<intervals.length;i++){
        
            if(newInterval[1] < intervals[i][0]){
                result.add(newInterval);
                newInterval = intervals[i];
                continue;
            }
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
        }

        result.add(newInterval);

        return result.toArray(new int[result.size()][]);

    }
}
