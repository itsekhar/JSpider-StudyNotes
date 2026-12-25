// write a java program to reverse a string?

public class RevString {
    public static void main(String[] args) {
        String str = "java is very easy", rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        System.out.println(rev);
    }
}
