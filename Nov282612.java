import java.util.LinkedList;
import java.util.Queue;

public class Nov282612 {

    public static void main(String[] args) {
        String s = "00110010";
        int minJump = 2, maxJump = 4;
        Nov282612 nov = new Nov282612();
        System.out.println("CanReach-->" + nov.canReach(s, minJump, maxJump));
    }

    public boolean canReach(String s, int minJump, int maxJump) {
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        int farthest = 0;
        while (!q.isEmpty()) {
            int t = q.poll();
            int start = Math.max(t + minJump, farthest + 1);
            for (int i = start; i < Math.max(t + maxJump + 1, s.length()); i++) {

                if (s.charAt(i) == '0') {
                    if (i == s.length() - 1) {
                        return true;
                    }
                    q.add(i);
                }
            }
            farthest = t + maxJump;
        }
        return false;
    }

}
