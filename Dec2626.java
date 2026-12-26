
import java.util.Deque;
import java.util.LinkedList;

public class Dec2626 {

    public int islandPerimeter(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int[][] directions = { { -1, 0 }, { 0, -1 }, { 1, 0 }, { 0, 1 } };
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    Deque<int[]> q = new LinkedList<>();
                    q.offer(new int[] { i, j });
                    visited[i][j] = true;
                    int perimeter = 0;
                    while (!q.isEmpty()) {
                        int[] cell = q.poll();
                        int x = cell[0], y = cell[1];
                        for (int[] d : directions) {
                            int nx = x + d[0], ny = y + d[1];
                            if (nx < 0 || ny < 0 || nx >= rows || ny >= cols || grid[nx][ny] == 0) {
                                perimeter++;
                            } else if (!visited[nx][ny]) {
                                visited[nx][ny] = true;
                                q.offer(new int[] { nx, ny });
                            }
                        }
                    }
                    return perimeter;
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int[][] grid = {
                { 1, 1, 0, 0 },
                { 1, 0, 0, 0 },
                { 1, 1, 1, 0 },
                { 0, 0, 1, 1 } };
        Dec2626 dec = new Dec2626();
        System.out.println("island-->" + dec.islandPerimeter(grid));
    }

}
