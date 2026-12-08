class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<Integer> cars = new ArrayList<>();
        for (int i = 0; i < position.length; i++) {
            cars.add(i);
        }

        // target에 가까운 자동차부터 정렬
        cars.sort((a, b) -> Integer.compare(position[b], position[a]));

        double prevTime = 0;
        int fleet = 0;

        for (int i = 0; i < position.length; i++) {
            int curIndex = cars.get(i);
            double time = (double)(target - position[curIndex])
                          / speed[curIndex];

            // 앞의 fleet을 따라잡을 수 없으면 새로운 fleet
            if (prevTime < time) {
                prevTime = time;
                fleet++;
            }
        }

        return fleet;
    }
}