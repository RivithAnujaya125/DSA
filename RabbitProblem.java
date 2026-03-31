// Rabbit Problem (Fibonacci Sequence)
// A pair of rabbits produces a new pair every month.
// Each new pair becomes productive after 1 month.
// How many pairs are there after n months? (Fibonacci sequence)
public class RabbitProblem {

    // Recursive approach - O(2^n) time, O(n) space
    public static long rabbitsRecursive(int months) {
        if (months <= 0) throw new IllegalArgumentException("Months must be >= 1");
        if (months == 1 || months == 2) return 1;
        return rabbitsRecursive(months - 1) + rabbitsRecursive(months - 2);
    }

    // Iterative approach - O(n) time, O(1) space
    public static long rabbitsIterative(int months) {
        if (months <= 0) throw new IllegalArgumentException("Months must be >= 1");
        if (months == 1 || months == 2) return 1;

        long prev2 = 1; // f(1)
        long prev1 = 1; // f(2)
        long current = 0;

        for (int i = 3; i <= months; i++) {
            current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        return current;
    }

    // Memoized recursive approach - O(n) time, O(n) space
    private static long[] memo;

    public static long rabbitsMemo(int months) {
        if (months <= 0) throw new IllegalArgumentException("Months must be >= 1");
        memo = new long[months + 1];
        return memoHelper(months);
    }

    private static long memoHelper(int n) {
        if (n == 1 || n == 2) return 1;
        if (memo[n] != 0) return memo[n];
        memo[n] = memoHelper(n - 1) + memoHelper(n - 2);
        return memo[n];
    }

    public static void main(String[] args) {
        System.out.println("Month | Pairs (Iterative) | Pairs (Memoized)");
        System.out.println("------+-------------------+-----------------");

        for (int month = 1; month <= 15; month++) {
            long iterResult = rabbitsIterative(month);
            long memoResult = rabbitsMemo(month);
            System.out.printf("  %-4d|       %-12d|     %d%n", month, iterResult, memoResult);
        }

        System.out.println("\nRecursive check for month 10: " + rabbitsRecursive(10));
        System.out.println("Iterative check for month 10: " + rabbitsIterative(10));
    }
}
