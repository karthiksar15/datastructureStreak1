import java.util.LinkedList;
import java.util.Queue;

public class Dec26264 {

    public static void main(String[] args) {
        int[][] grid = {
                { 0, 1, 1, 0, 1 },
                { 1, 0, 1, 0, 1 },
                { 0, 1, 1, 0, 1 },
                { 0, 1, 0, 0, 1 } };
        Dec26264 dec = new Dec26264();
        System.out.println("maxArea-->" + dec.maxAreaOfIsland(grid));
    }

    private static int[][] directions = { { -1, 0 }, { 0, -1 }, { 1, 0 }, { 0, 1 } };

    public int maxAreaOfIsland(int[][] grid) {
        int ROWS = grid.length, COLS = grid[0].length;
        int area = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == 1) {
                    area = Math.max(bfs(grid, r, c), area);
                }
            }
        }
        return area;
    }

    public int bfs(int[][] grid, int r, int c) {
        grid[r][c] = 0;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] { r, c });
        int area = 1;
        while (!q.isEmpty()) {
            int[] temp = q.poll();
            for (int i = 0; i < directions.length; i++) {
                int nr = temp[0] + directions[i][0];
                int nc = temp[1] + directions[i][1];
                if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length && grid[nr][nc] == 1) {
                    area++;
                    q.add(new int[] { nr, nc });
                    grid[nr][nc] = 0;
                }
            }
        }
        return area;
    }

}
