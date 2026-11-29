import java.util.LinkedList;
import java.util.Queue;

public class Nov29266 {

    public static void main(String[] args) {
        String s = "00110010";
        int minJump = 2, maxJump = 4;
        Nov29266 nov = new Nov29266();
        System.out.println("canReach-->" + nov.canReach(s, minJump, maxJump));
    }

    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        int farthest = 0;
        while (!q.isEmpty()) {
            int t = q.poll();
            int start = Math.max(t + minJump, farthest + 1);
            for (int i = start; i < Math.min(i + maxJump + 1, n); i++) {
                if (s.charAt(i) == '0') {
                    q.add(i);
                    if (i == n - 1)
                        return true;
                }
            }
            farthest = maxJump + 1;
        }
        return false;
    }

}
