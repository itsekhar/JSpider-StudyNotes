public class pattern3 {
    public static void main(String[] args) {
        int n = 5;
        int x = 1;
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n; j++) {
                if (j <= i)
                    System.out.print(x++ + " ");
                else
                    System.out.print("    ");
            }
            System.out.println();
        }
    }
}