class Solution {
    int n;
    int m;
    boolean[][] visited;

    public boolean exist(char[][] board, String word) {
        n = board.length;
        m = board[0].length;
        visited = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (solve(word, board, i, j, new StringBuilder())) {
                    return true;
                }
            }
        }

        return false;
    }

    boolean solve(String word, char[][] b, int i, int j, StringBuilder temp) {
        if (temp.length() == word.length()) {
            return true;
        }

        if (i >= n || j >= m || i < 0 || j < 0) {
            return false;
        }

        if (visited[i][j]) {
            return false;
        }

        if (b[i][j] != word.charAt(temp.length())) {
            return false;
        }

        visited[i][j] = true;
        temp.append(b[i][j]);

        boolean right = solve(word, b, i, j + 1, temp);
        boolean left = solve(word, b, i, j - 1, temp);
        boolean down = solve(word, b, i + 1, j, temp);
        boolean up = solve(word, b, i - 1, j, temp);

        visited[i][j] = false;
        temp.deleteCharAt(temp.length() - 1);

        return right || left || down || up;
    }
}