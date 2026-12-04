import java.util.Arrays;

public class arraySquare {
    public static void main(String[] args) {
        int[]a={2,3,4};
        for(int i=0;i<a.length;i++){
            a[i]*=a[i];
        }
        System.out.println(Arrays.toString(a));
    }
}
