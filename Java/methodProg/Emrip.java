public class Emrip {
    public static void main(String[] args) {
        // int n = 13;
        System.out.println(isEmrip(13));
    }
    public static int reverse(int n) {
        int rev = 0;
        while (n > 0) {
            int r = n % 10;
            rev = (rev * 10) + r;
            n /= 10;
        }
        return rev;
    }
    public static boolean isPrime(int n){
        if(n<=1)
            return false;
        for(int i=2;i<=n/2;i++){
            if(n%i==0)
                return false;
        }
        return true;
    }
    public static boolean isEmrip(int n){
        return isPrime(n)&&isPrime(reverse(n));
    }
}
