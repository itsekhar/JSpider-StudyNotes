public class contain {
    public static void main(String[] args) {
        String s="India", vowel="aeiouAEIOU",res="";
        for(int i=0;i<vowel.length();i++){
            char ch=vowel.charAt(i);
            if(!s.contains(ch+""))res+=ch;
        }
        System.out.println(res);
    }
}