import java.util.Arrays;

public class selectionSort {
    public static void main(String[] args) {
        int[] a = { 5, 3, 2, 1, 0 };
        Sort(a);
        System.out.println(Arrays.toString(a));
    }

    public static void Sort(int[] a) {
        for (int i = 0; i < a.length; i++) {
            int minIndex = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[minIndex])
                    minIndex = j;
            }
            int temp = a[i];
            a[i] = a[minIndex];
            a[minIndex] = temp;
        }
    }
}
