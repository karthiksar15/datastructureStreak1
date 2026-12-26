import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Dec26266 {

    public static void main(String[] args) {
        int[][] grid = {
                { 2147483647, -1, 0, 2147483647 },
                { 2147483647, 2147483647, 2147483647, -1 },
                { 2147483647, -1, 2147483647, -1 },
                { 0, -1, 2147483647, 2147483647 } };
        Dec26266 dec = new Dec26266();
        dec.islandsAndTreasure(grid);
        System.out.println("island-->" + Arrays.deepToString(grid));
    }

    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    q.add(new int[] { i, j });
                }
            }
        }
        if (q.isEmpty())
            return;
        int[][] dirs = { { -1, 0 }, { 0, -1 }, { 1, 0 }, { 0, 1 } };
        while (!q.isEmpty()) {
            int[] node = q.poll();
            int row = node[0];
            int col = node[1];
            for (int[] d : dirs) {
                int r = row + d[0];
                int c = col + d[1];
                if (r >= m || r < 0 || c >= n || c < 0 || grid[r][c] != Integer.MAX_VALUE) {
                    continue;
                }
                q.add(new int[] { r, c });
                grid[r][c] = grid[row][col] + 1;
            }
        }
    }

}
