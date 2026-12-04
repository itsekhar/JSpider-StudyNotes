class primeNum {
  public static void main(String[] args) {
    boolean flag = true;
    int n = 11;
    if (n <= 1)
      flag = false;
    for (int i = 2; i <= n / 2; i++) {
      if (n % i == 0) {
        flag = false;
        break;
      }
    }
    if (flag)
      System.out.println(n + " is a prime num");
    else
      System.out.println(n + " is not a prime num");
  }
}