class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<Integer> cars = new ArrayList<>();
        for(int i=0;i<position.length;i++){
            cars.add(i);
        }
        cars.sort((a,b)->position[b] - position[a]);

        Stack<Double> stk = new Stack<>();

        for(int i=0;i<position.length;i++){
            int curIndex = cars.get(i);
            double time = (double)(target - position[curIndex])/speed[curIndex];

            if(!stk.isEmpty() && time <= stk.peek()) continue; // merge
            stk.push(time);
        }

        return stk.size();
    }
}
