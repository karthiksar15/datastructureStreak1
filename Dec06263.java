import java.util.ArrayList;
import java.util.List;

public class Dec06263 {

    class Interval {
        int start;
        int end;

        public Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    public static void main(String[] args) {
        Dec06263 dec = new Dec06263();
        int[][] meetings = { { 1, 10 }, { 2, 10 }, { 3, 10 }, { 4, 10 } };
        System.out.println("canAttend-->" + dec.mostBooked(2, meetings));
    }

    public int mostBooked(int n, int[][] meetings) {
    }

}
