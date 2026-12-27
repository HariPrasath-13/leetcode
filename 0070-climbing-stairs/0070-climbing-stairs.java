import java.util.Arrays;

class Solution {
    static int[] m;

    public int climbStairs(int n) {
        m = new int[n + 1];
        Arrays.fill(m, -1);

        return solve(n);
    }

    static int solve(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        if (m[n] == -1) {
            m[n] = solve(n - 1) + solve(n - 2);
        }

        return m[n];
    }
}