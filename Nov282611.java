import java.util.LinkedList;
import java.util.Queue;

public class Nov282611 {

    public static void main(String[] args) {
        String s = "00110010";
        int minJump = 2, maxJump = 4;
        Nov282611 nov = new Nov282611();
        System.out.println("canReach-->" + nov.canReach(s, minJump, maxJump));
    }

    public boolean canReach(String s, int minJump, int maxJump) {
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        int n = s.length();
        int farthest = 0;
        while (!q.isEmpty()) {
            int t = q.poll();
            int start = Math.max(t + minJump, farthest + 1);
            for (int j = start; j < Math.min(t + maxJump + 1, n); j++) {
                if (s.charAt(j) == '0') {
                    q.add(j);
                    if (j == n - 1)
                        return true;
                }
            }
            farthest = t + maxJump;
        }
        return false;
    }

}
