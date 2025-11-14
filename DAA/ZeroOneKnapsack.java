import java.util.Scanner;

public class ZeroOneKnapsack {

    /**
     * Solves the 0-1 knapsack problem using dynamic programming.
     * @param W The capacity of the knapsack.
     * @param wt An array of item weights.
     * @param val An array of item values.
     * @param n The number of items.
     * @return The maximum value that can be put in a knapsack of capacity W.
     */
    public static int solve(int W, int[] wt, int[] val, int n) {
        // Create a DP table to store results of subproblems.
        // dp[i][w] will be the maximum value that can be obtained with
        // the first 'i' items and a knapsack capacity of 'w'.
        int[][] dp = new int[n + 1][W + 1];

        // Build the table in a bottom-up manner.
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (i == 0 || w == 0) {
                    // Base case: If there are no items or no capacity, the value is 0.
                    dp[i][w] = 0;
                } else if (wt[i - 1] <= w) {
                    // If the current item's weight is less than or equal to the current capacity 'w',
                    // we have two choices:
                    // 1. Include the item: value of the item + max value from remaining capacity.
                    // 2. Exclude the item: max value from the previous set of items.
                    // We take the maximum of these two choices.
                    dp[i][w] = Math.max(val[i - 1] + dp[i - 1][w - wt[i - 1]], dp[i - 1][w]);
                } else {
                    // If the current item's weight is more than the capacity 'w',
                    // we cannot include it. So, the value is the same as the previous state.
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // The final answer is in the bottom-right cell of the table.
        return dp[n][W];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = scanner.nextInt();

        int[] val = new int[n];
        int[] wt = new int[n];

        System.out.println("Enter value and weight of each item:");
        for (int i = 0; i < n; i++) {
            val[i] = scanner.nextInt();
            wt[i] = scanner.nextInt();
        }

        System.out.print("Enter capacity of knapsack: ");
        int W = scanner.nextInt();

        int maxValue = solve(W, wt, val, n);
        System.out.println("Maximum value in 0-1 Knapsack = " + maxValue);

        scanner.close();
    }
}