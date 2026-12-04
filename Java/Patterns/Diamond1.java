public class Diamond1 {
    public static void main(String[] args) {
        int n = 5;
        int st = 1;
        int sp = n / 2;
        for (int i = 1; i <= n; i++) {
            int p = i;
            for (int j = 1; j <= sp; j++)
                System.out.print("  ");
            for (int k = 1; k <= st; k++)
                if (k <= i) {
                    System.out.print(k+" ");
                    p = k;
                } else {
                    System.out.print(--p+" ");
                }
            System.out.println();
            if (i <= n / 2) {
                sp--;
                st += 2;
            } else {
                sp++;
                st -= 2;
            }
        }
    }
}
