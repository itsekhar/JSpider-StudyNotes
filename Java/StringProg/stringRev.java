public class stringRev {
    public static void main(String[] args) {
        String s = "javadev", rev = "";
        for (int i = s.length() - 1; i >= 0; i--)
            rev += s.charAt(i);
        System.out.println(rev);
    }
}
