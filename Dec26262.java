public class Dec26262 {

    public int findJudge(int n, int[][] trust) {
        int[] delta = new int[n + 1];
        for (int[] t : trust) {
            delta[t[0]] -= 1;
            delta[t[1]] += 1;
        }
        for (int i = 1; i <= n; i++) {
            if (delta[i] == n - 1)
                return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int n = 4;
        int[][] trust = { { 1, 3 }, { 4, 3 }, { 2, 3 } };
        Dec26262 dec = new Dec26262();
        System.out.println("findJudge-->" + dec.findJudge(n, trust));
    }

}
