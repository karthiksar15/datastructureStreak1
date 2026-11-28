import java.util.LinkedList;
import java.util.Queue;

public class Nov28264 {

    public static void main(String[] args) {
        String s = "00110010";
        int minJump = 2, maxJump = 4;
        Nov28264 nov = new Nov28264();
        System.out.println("canReach--->" + nov.canReach(s, minJump, maxJump));

    }

    public boolean canReach(String s, int minJump, int maxJump) {
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        int farthest = 0;
        while (!q.isEmpty()) {
            int k = q.poll();
            int start = Math.max(k + minJump, farthest + 1);
            for (int i = start; i < Math.min(start + maxJump, s.length()); i++) {
                if (s.charAt(i) == '0') {
                    q.add(i);
                    if (i == s.length() - 1)
                        return true;
                }
            }
            farthest = k + maxJump;
        }
        return false;
    }

}
