class Solution {
    int r2;
    int c2;
    boolean visited[][];

    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> farmland = new ArrayList<>();
        visited = new boolean[land.length][land[0].length];

        for (int i = 0; i < land.length; i++) {
            for(int j = 0; j < land[0].length; j++) {
                if(land[i][j] == 1 && !visited[i][j]) {
                    int r1 = i;
                    int c1 = j;

                    r2 = i;
                    c2 = j;

                    helper(land, i, j);
                    int coordinates[] = new int[] {r1, c1, r2, c2};
                    farmland.add(coordinates);
                }
            }
        }

        if(farmland.size() == 0) {
            return new int[0][0];
        }

        int res[][] = new int[farmland.size()][4];

        for(int i = 0; i < farmland.size(); i++) {
            int coordinates[] = farmland.get(i);

            for(int j = 0; j < 4; j++) {
                res[i][j] = coordinates[j];
            }
        }

        return res;
    }

    void helper(int land[][], int i, int j) {
        if(i < 0 || i == land.length || j < 0 || j == land[0].length || land[i][j] == 0 || visited[i][j]) return;


        visited[i][j] = true;

        r2 = Math.max(r2, i);
        c2 = Math.max(c2, j);

        helper(land, i + 1, j);
        helper(land, i, j + 1);
        helper(land, i - 1, j);
        helper(land, i, j - 1);
    }
}