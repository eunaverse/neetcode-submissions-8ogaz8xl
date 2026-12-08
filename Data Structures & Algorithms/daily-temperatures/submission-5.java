class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<int[]> stk = new Stack<>();
        int[] res = new int[temperatures.length];
        Arrays.fill(res, 0);

        for(int i=0;i<temperatures.length;i++){
            while(!stk.isEmpty() && stk.peek()[1] < temperatures[i]){
                res[stk.peek()[0]] = i - stk.peek()[0];
                stk.pop();
            }
            stk.push(new int[]{i, temperatures[i]});
        }

        return res;
    }
}
