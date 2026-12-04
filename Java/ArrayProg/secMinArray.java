public class secMinArray {
    public static void main(String[] args) {
        int[] arr = { 1, 6, 5, 6, 4, 3, 2, 2, 4, 6, 6, 8, 10 };
        int min1 = arr[1], min2 = arr[0];
        if (arr[0] < arr[1]) {
            min1 = arr[0];
            min2 = arr[1];
        }
        for (int i = 2; i < arr.length; i++) {
            if (arr[i] < min1) {
                min2 = min1;
                min1 = arr[i];
            } else if (arr[i] < min2 && arr[i] != min1)
                min2 = arr[i];
        }
        System.out.println(min2);
    }
}
