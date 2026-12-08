class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        boolean[] dp = new boolean[n];
        Set<String> wordSet = new HashSet<>(wordDict);

        for (int i = 0; i < n; i++) {
            // 처음부터 i까지 하나의 단어인 경우
            if (wordSet.contains(s.substring(0, i + 1))) {
                dp[i] = true;
            } else {
                for (int j = 0; j < i; j++) {
                    // 0~j까지 분리 가능하고, j+1~i가 단어인 경우
                    if (dp[j] && wordSet.contains(s.substring(j + 1, i + 1))) {
                        dp[i] = true;
                        break;
                    }
                }
            }
        }

        return dp[n - 1];
    }
}