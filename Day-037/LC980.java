class Solution {
    public void pathCalc(int[][] grid, int count[], boolean[][] vis, int totalAvail, int i, int j, int[] end) {
        vis[i][j] = true;
        totalAvail--;

        if(totalAvail == 0 && grid[i][j] == grid[end[0]][end[1]]) {
            count[0]++;
        }

        if(grid[i][j] == grid[end[0]][end[1]]) {
            vis[i][j] = false;
            return;
        }

        if(i < grid.length - 1 && !vis[i + 1][j]) {
            pathCalc(grid, count, vis, totalAvail, i + 1, j, end);
        }

        if(j < grid[0].length - 1 && !vis[i][j + 1]) {
            pathCalc(grid, count, vis, totalAvail, i, j + 1, end);
        }

        if(i > 0 && !vis[i - 1][j]) {
            pathCalc(grid, count, vis, totalAvail, i - 1, j, end);
        }

        if(j > 0 && !vis[i][j - 1]) {
            pathCalc(grid, count, vis, totalAvail, i, j - 1, end);
        }

        vis[i][j] = false;
    }
    public int uniquePathsIII(int[][] grid) {
        boolean vis[][] = new boolean[grid.length][grid[0].length];
        int totalAvail = 0;
        int[] start = {0, 0};
        int[] end = {0, 0};
        int[] count = {0};
        
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == -1) {
                    vis[i][j] = true;
                } else {
                    totalAvail++;
                }

                if(grid[i][j] == 1) {
                    start[0] = i;
                    start[1] = j;
                }

                if(grid[i][j] == 2) {
                    end[0] = i;
                    end[1] = j;
                }
            }
        }

        pathCalc(grid, count, vis, totalAvail, start[0], start[1], end);

        return count[0];
    }
}