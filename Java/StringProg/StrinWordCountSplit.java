public class StrinWordCountSplit {
    public static void main(String[] args) {
        String s = "java is very very easy java";
        int count = 1;
        String[] str = s.split(" ");
        for (int i = 0; i < str.length; i++) {
            if(str[i]=="")continue;
            for (int j = i + 1; j < str.length; j++) {
                if (str[i].equals(str[j])) {
                    str[j] = "";
                    count++;
                }
            }
            System.out.println(str[i] +"="+ count);
        }
    }
}