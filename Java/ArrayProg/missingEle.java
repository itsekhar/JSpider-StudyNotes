public class missingEle {
    public static void main(String[] args) {
        int[] a = { 1, 2, 3, 8, 7, 9, 4, 6 };
        int n = a.length + 1;
        int sum = 0, exptSum = n * (n + 1) / 2;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        System.out.println("Missing Element is :" + (exptSum - sum));
    }
}