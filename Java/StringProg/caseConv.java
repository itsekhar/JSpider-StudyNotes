public class caseConv {
    public static void main(String[] args) {
        String s = "aBcD", res = "";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 'a' && ch <= 'z')
                ch -= 32;
            else if (ch >= 'A' && ch <= 'Z')
                ch += 32;
            res += ch;
        }
        System.out.println(res);
    }
}