public class stringRevRec {
    public static void main(String[] args) {
        System.out.println(rev("sekhar"));
    }
    public static String rev(String s){
        String rev="";
        for(int i=s.length()-1;i>=0;i--)
            rev+=s.charAt(i);
        return rev;
    }
}
