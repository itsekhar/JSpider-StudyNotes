public class pattern2 {
    public static void main(String[] args) {
        int n = 19;
        for(int i= n;i>=1;i--){
            for(int j=1;j<=n;j++){
                if(j<=i)
                    System.out.print(j+" ");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
