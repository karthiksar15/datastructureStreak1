import java.util.ArrayList;
import java.util.List;

public class Dec2826 {

    public static void main(String[] args) {
        int numCourses = 4;
        int[][] prerequisites = { { 1, 0 }, { 2, 1 }, { 3, 2 } };
        int[][] queries = { { 0, 1 }, { 3, 1 } };
        Dec2826 dec = new Dec2826();
        System.out.println("checkIf--->" + dec.checkIfPrerequisite(numCourses, prerequisites, queries));
    }

    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        boolean[][] adj = new boolean[numCourses][numCourses];
        List<Boolean> res = new ArrayList<>();
        for (int[] pre : prerequisites) {
            adj[pre[0]][pre[1]] = true;
        }
        for (int k = 0; k < numCourses; k++) {
            for (int i = 0; i < numCourses; i++) {
                for (int j = 0; j < numCourses; j++) {
                    adj[i][j] = adj[i][j] || adj[i][k] && adj[k][j];
                }
            }
        }
        for (int[] q : queries) {
            res.add(adj[q[0]][q[1]]);
        }
        return res;
    }

}
