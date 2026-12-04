import java.util.Arrays;

public class bubbleSort {
    public static void main(String[] args) {
        int[] a = { 5, 4, 8, 0, 4, 3, 9, 1, 5, 3, 0, 2 };
        Sort(a);
        System.out.println(Arrays.toString(a));
    }

    public static void Sort(int[] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
    }
}