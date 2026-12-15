class Solution {
        /*
        #########################################################################
        #                                                                       #
        #  =============================================                      #
        #                  SIDDARDHA CHILUVERU                                  #
        #  =============================================                      #
        #                                                                       #
        #  Author      : Siddardha Chiluveru                                     #
        #  Description : Solution / Code / Project                                #
        #  Date        : 2026-15-12                                               #
        #                                                                       #
        #########################################################################
        */
    int k1 = 0;
    int k2 = 0;
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        int[][] seen = new int[n][m];
        ArrayList<int[]> arr = new ArrayList<>();
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                if (land[i][j] == 1 && seen[i][j] == 0) {
                    k1 = 0;
                    k2 = 0;
                    dfs(land, seen, i, j, n, m);
                    arr.add(new int[]{i, j, k1, k2});
                }
        int[][] ans = new int[arr.size()][4];
        for (int i = 0; i < ans.length; i++)
            ans[i] = arr.get(i);
        return ans;
    }
    void dfs(int[][] land, int[][] seen, int i, int j, int n, int m) {
        seen[i][j] = 1;
        k1 = Math.max(k1, i);
        k2 = Math.max(k2, j);
        //move right
        int newi = i + 0;
        int newj = j + 1;
        if (newj < m && newi < n && seen[newi][newj] == 0 && land[newi][newj] == 1)
            dfs(land, seen, newi, newj, n, m);
        newi = i + 1;
        newj = j;
        if (newj < m && newi < n && seen[newi][newj] == 0 && land[newi][newj] == 1)
            dfs(land, seen, newi, newj, n, m);
    }
}