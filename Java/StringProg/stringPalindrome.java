public class stringPalindrome {
    public static void main(String[] args) {
        System.out.println(isPalindrom("malayalam"));
        System.out.println(isPalindrom("madam"));
        System.out.println(isPalindrom("chandra sekhar"));
    }
    public static boolean isPalindrom(String s){
        int i=0,j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!= s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
}
