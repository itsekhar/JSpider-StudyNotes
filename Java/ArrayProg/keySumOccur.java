public class keySumOccur {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 1, 4, 6, 2, 4, 1 };
        int key = 5, count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == key)
                    count++;
            }
        }
        System.out.println(count);
    }
}