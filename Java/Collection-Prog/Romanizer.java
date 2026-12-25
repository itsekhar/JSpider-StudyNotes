
import java.util.LinkedHashMap;
import java.util.Map;

public class Romanizer {
    public static void main(String[] args) {
        int num = 1096;
        if (num <= 3572 && num > 0)
            System.out.println(convert(num));
        else
            System.out.println("this num can't convert into roman number");
    }

    public static String convert(int num) {
        Map<Integer, String> m = new LinkedHashMap<Integer, String>();
        m.put(1, "I");
        m.put(4, "IV");
        m.put(5, "V");
        m.put(9, "IX");
        m.put(10, "X");
        m.put(40, "XL");
        m.put(50, "L");
        m.put(90, "XC");
        m.put(100, "C");
        m.put(400, "CD");
        m.put(500, "D");
        m.put(900, "CM");
        m.put(1000, "M");
        int[] a = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
        String res = "";
        for (int n : a) {
            while (num >= n) {
                res += m.get(n);
                num -= n;
            }
        }
        return res;
    }
}
