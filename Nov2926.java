public class Nov2926 {

    public static void main(String[] args) {
        int[] bills = { 5, 10, 5, 5, 20 };
        Nov2926 nov = new Nov2926();
        System.out.println("lemonade change--->" + nov.lemonadeChange(bills));
    }

    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
        for (int b : bills) {
            if (b == 5) {
                five++;
            } else if (b == 10) {
                ten++;
                five--;
            } else if (ten > 0) {
                ten--;
                five--;
            } else {
                five -= 3;
            }
            if (five < 0)
                return false;
        }
        return true;
    }

}
