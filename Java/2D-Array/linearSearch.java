import java.util.Arrays;

public class linearSearch {
    public static void main(String[] args) {
        int[][] a = { { 10, 20, 30 },
                { 40, 50, 60 },
                { 70, 80, 90 } };
        System.out.println(Arrays.toString(Search(a, 80)));
    }

    public static int[] Search(int[][] a, int key) {
        int[] res = new int[2];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] == key) {
                    res[0] = i;
                    res[1] = j;
                }
            }
        }
        return res;
    }
}