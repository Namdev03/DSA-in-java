
package Recursion;

public class CoinChange {

    static int solve(int amount, int[] coins, int index) {

        // Base case: Amount completed
        if (amount == 0) {
            return 1;
        }

        // No coins left
        if (index >= coins.length) {
            return 0;
        }
        // Include
        int include = 0;
        if (coins[index] <= amount) {
            include = solve(amount - coins[index], coins, index);
        }

        // Exclude
        int exclude = solve(amount, coins, index + 1);

        return include + exclude;
    }

    public static void main(String[] args) {

        int amount = 5;
        int[] coins = {1,2,3,4, 5};

        int ans = solve(amount, coins, 0);

        System.out.println(ans);
    }
}
