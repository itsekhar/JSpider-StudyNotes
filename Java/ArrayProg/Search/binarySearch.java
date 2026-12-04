public class binarySearch {
    public static void main(String[] args) {
        int[] a = { 10, 15, 20, 25, 30, 35, 40, 45, 50 };
        System.out.println(Search(a, 45));
    }

    public static int Search(int[] a, int key) {
        int st = 0;
        int end = a.length - 1;
        while (st <= end) {
            int mid = (st + end) / 2;
            if (key == a[mid])
                return mid;
            else if (key < a[mid])
                end = mid - 1;
            else
                st = mid + 1;
        }
        return -1;
    }
}
