// write a java program to count words in a string?

public class WordCount {
    public static void main(String[] args) {
        String s = "java is very very easy";
        int count = 0;
        // char[] ch = s.toCharArray();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ' && (i==0 || s.charAt(i-1)==' '))
                count++;
        }
        System.out.println(count);
    }
}