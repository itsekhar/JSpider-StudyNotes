public class secHighPrime {
    public static void main(String[] args) {
        range(100, 1, 0);
    }

    public static void range(int end, int st, int count) {
        if (end < st)
            return;
        if (isPrime(end)) {
            count++;
            if (count == 2) {
                System.out.println(end);
                return;
            }
        }
        range(end - 1, st, count);
    }

    public static boolean isPrime(int n) {
        return isPrime(n, n / 2);
    }

    public static boolean isPrime(int n, int i) {
        if (i == 1)
            return true;
        if (n <= 1 || n % i == 0)
            return false;
        return isPrime(n, i - 1);
    }
}