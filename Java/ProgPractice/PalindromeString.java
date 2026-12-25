// write a java program to find given string is palindrome or not?

public class PalindromeString {
    public static void main(String[] args) {
        String s="madam", res="";
        for(int i=s.length()-1;i>=0;i--){
            res+=s.charAt(i);
        }
        if(res.equals(s))
            System.out.println(s+" is palindrome");
        else
            System.out.println(s+" is not palindrome");
    }
}
