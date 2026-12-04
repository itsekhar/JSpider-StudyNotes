public class linearSearch {
    public static void main(String[] args) {
        int[] a = { 3, 4, 5, 2, 1, 9, 5, 8, 7 };
        System.out.println(Search(a, 5));
        System.out.println(Search(a, 9));
        System.out.println(Search(a, 8));
        System.out.println(Search(a, 3));
        System.out.println(Search(a, 10));
    }

    public static int Search(int[] a, int key) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key)
                return i;
        }
        return -1;
    }
}
