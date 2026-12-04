import java.util.Arrays;

public class mergeSort {
    public static void main(String[] args) {
        int[] arr = { 4, 1, 7, 9, 2, 1, 3, 4 };
        Sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void Sort(int[] arr) {
        if (arr.length == 1)
            return;
        int[] left = new int[arr.length / 2];
        int[] right = new int[arr.length - left.length];
        for (int i = 0; i < left.length; i++) {
            left[i] = arr[i];
        }
        for (int j = 0; j < right.length; j++) {
            right[j] = arr[j + left.length];
        }

        Sort(left);
        Sort(right);
        Merge(left, right, arr);
    }

    public static void Merge(int[] a, int[] b, int[] c) {
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j])
                c[k++] = a[i++];
            else
                c[k++] = b[j++];
        }
        while (i < a.length)
            c[k++] = a[i++];
        while (j < b.length)
            c[k++] = b[j++];
    }
}