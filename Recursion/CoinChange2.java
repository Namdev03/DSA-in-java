
package Recursion;

public class CoinChange2 {

    static int solve(int[] coins, int amount) {

        if (amount == 0) {
            return 0;
        }

        if (amount < 0) {
            return Integer.MAX_VALUE;
        }

        int mini = Integer.MAX_VALUE;

        for (int coin : coins) {

            int ans = solve(coins, amount - coin);

            if (ans != Integer.MAX_VALUE) {
                int totalCoins = ans + 1;
                mini = Math.min(mini, totalCoins);
            }
        }

        return mini;
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        int amount = 11;

        int ans = solve(coins, amount);
        System.out.println(ans);
    }
}
