import java.util.Arrays;

public class shiftZeroToLeft {
    public static void main(String[] args) {
        int[] a = { 3, 0, 2, 0, 1, 0 };
        for (int i = 0; i < a.length; i++) {
            for(int j =i+1;j<a.length;j++){
                if(a[i]!=0 && a[j]==0){
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
