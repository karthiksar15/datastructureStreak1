public class Nov28265 {

    public static void main(String[] args) {
        int[] bills = { 5, 10, 5, 5, 20 };
        Nov28265 nov = new Nov28265();
        System.out.println("lemonade--->" + nov.lemonadeChange(bills));
    }

    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0, tot = 0;
        for (int i : bills) {
            if (i == 5) {
                five++;
            } else if (i == 10) {
                five--;
                ten++;
            } else if (ten > 0) {
                five--;
                ten--;
            } else {
                five -= 3;
            }
            if (five < 0)
                return false;
        }
        return true;
    }

}
