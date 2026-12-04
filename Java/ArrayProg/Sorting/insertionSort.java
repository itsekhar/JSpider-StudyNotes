import java.util.Arrays;

public class insertionSort {
    public static void main(String[] args) {
        int[] a = { 5, 6, 8, 9,9, 0, 3, 2,2, 1 };
        Sort(a);
        System.out.println(Arrays.toString(a));
    }

    public static void Sort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int j = i - 1, key = a[i];
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }
}