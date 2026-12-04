public class keyAccur {
    public static void main(String[] args) {
        String s="chandra sekhar";
        char key ='a';
        int count = 0;
        for(int i=0;i<s.length();i++){
            if(key==s.charAt(i))
                count++;
        }
        System.out.println(key+"="+count);
    }
}