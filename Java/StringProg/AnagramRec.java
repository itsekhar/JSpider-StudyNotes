public class AnagramRec {
    public static void main(String[] args) {
        System.out.println(isAnagram("keep", "peek"));
    }
    public static boolean isAnagram(String s1, String s2){
        if(s1.length()!=s2.length())
            return false;
        if(s1.length()==0 && s2.length()==0)
            return true;
        char ch = s1.charAt(0);
        return isAnagram(s1.replace(ch+"", ""), s2.replace(ch+"", ""));
    }
}