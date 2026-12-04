class primeNumInRange {
    public static void main(String[] args) {
        int st = 1, end = 10;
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
            if (flag){
                System.out.println(n);
                //break;   //it will print the smallest prime num from the given range
            }
        }
    }
}