public class MaxSubProg {
    public static void main(String[] args) {
        String s = "malayalam";
        String maxSub = "";
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 3; j < s.length(); j++) {
                String str = s.substring(i, j);
                if (isPalindrom(str)) {
                    if (str.length() > maxSub.length()) {
                        maxSub = str;
                    }
                }
            }
        }
        System.out.println(maxSub);
    }

    public static boolean isPalindrom(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
}
