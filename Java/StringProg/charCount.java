public class charCount {
    public static void main(String[] args) {
        String s= "Chandra_Sekhar@2001#";
        int lc=0,uc=0,nc=0,sp=0;
        for(int i=0;i<s.length();i++){
            char ch =s.charAt(i);
            if(ch>='a'&&ch<='z')
                lc++;
            else if(ch>='A'&&ch<='Z')
                uc++;
            else if(ch>='0'&&ch<='9')
                nc++;
            else
                sp++;
        }
        System.out.println("special character:"+sp);
        System.out.println("number count     :"+nc);
        System.out.println("upper case       :"+uc);
        System.out.println("lower case       :"+lc);
    }
}