public class neonNumInRange {
    public static void main(String[] args) {
        int st = 0, end = 5000;
        for (int j = st; j <= end; j++) {
            int n = j;
            int sq = n * n;
            int sum = 0;
            while (sq > 0) {
                sum += sq % 10;
                sq /= 10;
            }
            if (sum == n) {
                System.out.println(n);
                //break;   //it will print the smallest neon num from the given range
            }
        }
    }
}
