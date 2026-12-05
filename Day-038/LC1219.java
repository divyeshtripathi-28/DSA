class Solution {
    public void max(int[][] grid, boolean[][] vis, int count[], int maxPoss, int i, int j) {
        maxPoss += grid[i][j];
        vis[i][j] = true;

        if(i < grid.length - 1 && !vis[i + 1][j]) {
            max(grid, vis, count, maxPoss, i + 1, j);
        }

        if(j < grid[0].length - 1 && !vis[i][j + 1]) {
            max(grid, vis, count, maxPoss, i, j + 1);
        }

        if(i > 0 && !vis[i - 1][j]) {
            max(grid, vis, count, maxPoss, i - 1, j);
        }

        if(j > 0 && !vis[i][j - 1]) {
            max(grid, vis, count, maxPoss, i, j - 1);
        }

        count[0] = Math.max(count[0], maxPoss);

        vis[i][j] = false;
    }
    public int getMaximumGold(int[][] grid) {
        boolean vis[][] = new boolean [grid.length][grid[0].length];
        int[] count = {0};

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 0) {
                    vis[i][j] = true;
                }
            }
        }

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] != 0) {
                    max(grid, vis, count, 0, i, j);
                }
            }
        }

        return count[0];
    }
}