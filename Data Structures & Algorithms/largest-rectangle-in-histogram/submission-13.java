class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stk = new Stack<>();
        int result = 0;

        for (int i = 0; i < heights.length; i++) {
            while (!stk.isEmpty() && heights[stk.peek()] > heights[i]) {
                int height = heights[stk.pop()];

                // 왼쪽과 오른쪽의 더 작은 막대 사이 거리
                int width = stk.isEmpty() ? i : i - stk.peek() - 1;

                result = Math.max(result, height * width);
            }
            stk.push(i);
        }

        int n = heights.length;

        // 오른쪽에 더 작은 막대가 없는 경우
        while (!stk.isEmpty()) {
            int height = heights[stk.pop()];
            int width = stk.isEmpty() ? n : n - stk.peek() - 1;

            result = Math.max(result, height * width);
        }

        return result;
    }
}