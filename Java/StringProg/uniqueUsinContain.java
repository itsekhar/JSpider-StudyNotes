public class uniqueUsinContain {
    public static void main(String[] args) {
        String s="javadev",res="";
        for(int i =0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!res.contains(ch+""))
                res+=ch;
        }
        System.out.println(res);
    }
}
