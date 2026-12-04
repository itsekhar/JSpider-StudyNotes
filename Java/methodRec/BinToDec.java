public class BinToDec {
    public static void main(String[] args) {
        int n = 1100;
        System.out.println(binToDec(n, 0, 1));
    }

    public static int binToDec(int n, int dec, int i) {
        if (n == 0)
            return dec;
        return binToDec(n / 10, dec += (n % 10 * i), i * 2);
    }
}