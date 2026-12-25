// write a java program to arrange a character in a string?
// Input:” ram#123” output:”123#ram”

public class ArrangeCh {
    public static void main(String[] args) {
        String s = "ram#123", lwalpString = "", upalphString = "", numString = "", spString = "";
        char[] ch = s.toCharArray();
        for (int i = 0; i < s.length(); i++) {
            if (ch[i] >= 'a' && ch[i] <= 'z')
                lwalpString += ch[i];
            else if (ch[i] >= 'A' && ch[i] <= 'Z')
                upalphString += ch[i];
            else if (ch[i] >= '0' && ch[i] <= '9')
                numString += ch[i];
            else
                spString += ch[i];
        }

        System.out.println(numString + spString + lwalpString + upalphString);
    }
}