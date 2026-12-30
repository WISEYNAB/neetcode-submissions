class Solution {
    boolean[] row;
    boolean[] col;
    boolean[] rd;
    boolean[] ld;
    List<List<String>> ans;
    int m;
    public List<List<String>> solveNQueens(int n) {
        ans = new ArrayList<>();
        row = new boolean[n];
        col = new boolean[n];
        rd = new boolean[2 * n - 1];
        ld = new boolean[2 * n - 1];
        m = n;

        
        solve(n,new int[n][n],0);

        return ans;
    }

    void solve(int n, int[][] loc,int i) {
        if (n == 0) {
            List<String> temp = new ArrayList<>();
            for (int in = 0; in < m; in++) {
                String curr = "";
                for (int j = 0; j < m; j++) {
                    if (loc[in][j] == 1) {
                        curr += 'Q';
                    } else {
                        curr += '.';
                    }
                }
                temp.add(curr);
            }

            ans.add(new ArrayList<>(temp));

            return;
        }
        
            for (int j = 0; j < m; j++) {
                if (!row[i] && !col[j] && !ld[i + j] && !rd[i - j + (m - 1)]) {
                    row[i] = true;
                    col[j] = true;
                    ld[i + j] = true;
                    rd[i - j + (m - 1)] = true;
                    loc[i][j] = 1;
                    solve(n - 1, loc,i+1);
                    row[i] = false;
                    col[j] = false;
                    ld[i + j] = false;
                    rd[i - j + (m - 1)] = false;
                    loc[i][j] = 0;

                } else {
                    continue;
                }
            }

        return;
    }
}
