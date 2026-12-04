public class binarySearchUsinRec {
    public static void main(String[] args) {
        int[] a = { 10, 15, 20, 25, 30, 35, 40, 45, 50 };
        System.out.println(Search(a, 45, 0, a.length-1));
    }

    public static int Search(int[] a, int key, int st, int end) {
        if (st > end)
            return -1;
        int mid = (st + end) / 2;
        if (key == a[mid])
            return mid;
        else if (key > a[mid])
            st = mid + 1;
        else
            end = mid - 1;
        return Search(a, key, st, end);
    }
}
