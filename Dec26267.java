import java.util.LinkedList;
import java.util.Queue;

public class Dec26267 {
    public static void main(String[] args) {
        int[][] grid = { { 1, 1, 0 }, { 0, 1, 1 }, { 0, 1, 2 } };
        Dec26267 dec = new Dec26267();
        System.out.println("oranges--->" + dec.orangesRotting(grid));
    }

    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList();
        int res = 0;
        int fresh = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.add(new int[] { i, j });
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        int[][] directions = { { -1, 0 }, { 0, -1 }, { 1, 0 }, { 0, 1 } };
        while (fresh > 0 && (!q.isEmpty())) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] temp = q.poll();
                for (int[] d : directions) {
                    int nr = temp[0] + d[0];
                    int nc = temp[1] + d[1];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1) {
                        q.add(new int[] { nr, nc });
                        grid[nr][nc] = 0;
                        fresh--;
                    }
                }
            }
            res++;
        }
        return fresh == 0 ? res : -1;

    }
}
