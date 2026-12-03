import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

class Solution2 {
    public void run() {
        Random rnd = new Random();
        int m = 2 + rnd.nextInt(5);  // 2..6
        int n = 2 + rnd.nextInt(5);  // 2..6
        int[][] grid = new int[m][n];

        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++) {
                int p = rnd.nextInt(100);
                if (p < 15) grid[i][j] = 2;
                else if (p < 75) grid[i][j] = 1;
                else grid[i][j] = 0;
            }

        System.out.println("m = " + m + ", n = " + n);
        printMatrix(grid);
        System.out.println("Ответ (минут): " + orangesRotting(grid));
    }

    private void printMatrix(int[][] a) {
        for (int[] row : a) {
            for (int v : row) System.out.print(v + " ");
            System.out.println();
        }
    }

    public int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) q.offer(new int[]{r, c});
                else if (grid[r][c] == 1) fresh++;
            }
        if (fresh == 0) return 0;

        int minutes = 0;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        while (!q.isEmpty() && fresh > 0) {
            minutes++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] p = q.poll();
                for (int[] d : dirs) {
                    int nr = p[0] + d[0], nc = p[1] + d[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;
                        fresh--;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
        }
        return fresh == 0 ? minutes : -1;
    }
}