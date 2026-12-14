
class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        long ans = 0;

        // Count normal pyramids
        ans += count(grid, m, n, true);

        // Count inverse pyramids
        ans += count(grid, m, n, false);

        return (int) ans;
    }

    private long count(int[][] grid, int m, int n,
                       boolean normal) {

        int[] prev = new int[n];
        int[] curr = new int[n];

        long total = 0;

        for (int step = 0; step < m; step++) {

            int i = normal ? m - 1 - step : step;

            for (int j = 0; j < n; j++) {

                curr[j] = 0;

                if (grid[i][j] == 0) {
                    continue;
                }

                int height = 1;

                if (j > 0 && j < n - 1 && step > 0) {

                    height = 1 + Math.min(
                        prev[j - 1],
                        Math.min(prev[j], prev[j + 1])
                    );
                }

                curr[j] = height;

                total += height - 1;
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return total;
    }
}
