
class perfectNumInRange {
    public static void main(String[] args) {
        int st = 1, end = 500;
        for (int j = st; j <= end; j++) {
            int n = j, sum = 0;
            for (int i = 1; i <= n / 2; i++) {
                if (n % i == 0)
                    sum += i;
            }
            if (sum == n && sum != 0) {
                System.out.println(n);
                //break;   //it will print the smallest perfect num from the given range
            }
        }
    }
}