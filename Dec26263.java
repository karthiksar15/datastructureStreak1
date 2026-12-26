import java.util.Deque;
import java.util.LinkedList;

public class Dec26263 {

    private static final int[][] directions = { { 0, -1 }, { -1, 0 }, { 1, 0 }, { 0, 1 } };

    public static void main(String[] args) {
        Dec26263 dec = new Dec26263();
        char[][] grid = { { '0', '1', '1', '1', '0' }, { '0', '1', '0', '1', '0' }, { '1', '1', '0', '0', '0' },
                { '0', '0', '0', '0', '0' } };
        System.out.println("numIsands-->" + dec.numIslands(grid));
    }

    public int numIslands(char[][] grid) {
        int ROWS = grid.length;
        int COLS = grid[0].length;
        int island = 0;

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (grid[i][j] == '1') {
                    bfs(grid, i, j);
                    island++;
                }
            }
        }
        return island;
    }

    public void bfs(char[][] grid, int i, int j) {
        Deque<int[]> q = new LinkedList<>();
        q.offer(new int[] { i, j });
        grid[i][j] = '0';
        while (!q.isEmpty()) {
            int[] val = q.poll();
            for (int k = 0; k < directions.length; k++) {
                int nr = directions[k][0] + val[0];
                int nc = directions[k][1] + val[1];
                if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length && grid[nr][nc] == '1') {
                    q.add(new int[] { nr, nc });
                    grid[nr][nc] = '0';
                }
            }
        }
    }

}
