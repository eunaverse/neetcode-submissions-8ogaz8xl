class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        int idx = 0;
        Arrays.fill(dp, Integer.MAX_VALUE);

        for(int num:nums){
            int left = 0, right = idx;
            while(left<right){
                int mid = left + (right-left)/2;
                if(dp[mid] < num){
                    left = mid + 1;
                }else{
                    right = mid;
                }
            }

            dp[left] = num;
            if(left == idx) idx++;

        }

        return idx;
    }
}
