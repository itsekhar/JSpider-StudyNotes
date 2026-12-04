public class Boss {
    public static void main(String[] args) {
        String s = "BOSSS";
        char[] ch = s.toCharArray();
        for (int i = 1; i < ch.length; i++) {
            if (ch[i] == ch[i - 1]) {
                ch[i] = '$';
            }
        }
        System.out.println(ch);
    }
}