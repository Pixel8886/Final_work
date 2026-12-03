import java.util.Random;

class Solution5 {
    public void run() {
        Random rnd = new Random();
        int n = 1 + rnd.nextInt(8);
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) nums[i] = rnd.nextInt(100);

        System.out.print("nums = [");
        for (int i = 0; i < n; i++) System.out.print(nums[i] + (i < n - 1 ? ", " : ""));
        System.out.println("]");
        System.out.println("Ответ (монет): " + maxCoins(nums));
    }

    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] a = new int[n + 2];
        a[0] = 1; a[n + 1] = 1;
        for (int i = 0; i < n; i++) a[i + 1] = nums[i];

        int[][] dp = new int[n + 2][n + 2];
        for (int len = 1; len <= n; len++) {
            for (int l = 1; l <= n - len + 1; l++) {
                int r = l + len - 1;
                for (int k = l; k <= r; k++) {
                    int total = a[l - 1] * a[k] * a[r + 1]
                            + dp[l][k - 1] + dp[k + 1][r];
                    dp[l][r] = Math.max(dp[l][r], total);
                }
            }
        }
        return dp[1][n];
    }
}