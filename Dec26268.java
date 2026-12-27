import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Dec26268 {

    private int[][] directions = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int ROWS = heights.length;
        int COLS = heights[0].length;

        boolean[][] pac = new boolean[ROWS][COLS];
        boolean[][] atl = new boolean[ROWS][COLS];

        Queue<int[]> pacQueue = new LinkedList<>();
        Queue<int[]> atlQueue = new LinkedList<>();

        for (int c = 0; c < COLS; c++) {
            pacQueue.add(new int[] { 0, c });
            atlQueue.add(new int[] { ROWS - 1, c });
        }
        for (int r = 0; r < ROWS; r++) {
            pacQueue.add(new int[] { r, 0 });
            atlQueue.add(new int[] { r, COLS - 1 });
        }

        bfs(pacQueue, pac, heights);
        bfs(atlQueue, atl, heights);

        List<List<Integer>> res = new ArrayList<>();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (pac[r][c] && atl[r][c]) {
                    res.add(Arrays.asList(r, c));
                }
            }
        }
        return res;
    }

    public void bfs(Queue<int[]> q, boolean[][] ocean, int[][] heights) {
        while (!q.isEmpty()) {
            int[] temp = q.poll();
            int r = temp[0], c = temp[1];
            ocean[r][c] = true;
            for (int[] d : directions) {
                int nr = r + d[0], nc = c + d[1];
                if (nr >= 0 && nr < heights.length
                        && nc >= 0 && nc < heights[0].length && (!ocean[nr][nc]) && heights[nr][nc] >= heights[r][c]) {
                    q.add(new int[] { nr, nc });
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] heights = {
                { 4, 2, 7, 3, 4 },
                { 7, 4, 6, 4, 7 },
                { 6, 3, 5, 3, 6 } };
        Dec26268 dec = new Dec26268();
        System.out.println("pacific-->" + dec.pacificAtlantic(heights));
    }

}
