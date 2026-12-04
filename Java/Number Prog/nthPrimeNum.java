class nthPrimeNum {
    public static void main(String[] args) {
        int st = 1, end = 100, count = 0;
        for (int j = st; j <= end; j++) {
            boolean flag = true;
            int n = j;
            if (n <= 1)
                flag = false;
            for (int i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                count++;
                if (count == 5) {
                    System.out.println(j);
                    break;
                }
            }
        }
    }
}