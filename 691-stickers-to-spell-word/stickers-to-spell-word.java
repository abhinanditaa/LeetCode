
class Solution {
    public int minStickers(String[] stickers, String target) {
        int n = target.length();
        int total = 1 << n;

        int[][] freq = new int[stickers.length][26];

        for (int i = 0; i < stickers.length; i++) {
            for (char c : stickers[i].toCharArray()) {
                freq[i][c - 'a']++;
            }
        }

        int[] dp = new int[total];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == Integer.MAX_VALUE) continue;

            for (int[] sticker : freq) {
                int[] available = sticker.clone();
                int next = mask;

                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) == 0) {
                        int c = target.charAt(i) - 'a';

                        if (available[c] > 0) {
                            available[c]--;
                            next |= (1 << i);
                        }
                    }
                }

                if (next != mask) {
                    dp[next] = Math.min(dp[next], dp[mask] + 1);
                }
            }
        }

        return dp[total - 1] == Integer.MAX_VALUE ? -1 : dp[total - 1];
    }
}
