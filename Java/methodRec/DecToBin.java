public class DecToBin {
    public static void main(String[] args) {
        int n = 12;
        System.out.println(decToBin(n,0,1));
    }
    public static int decToBin(int n, int bin, int i){
        if(n==0) return bin;
        return decToBin(n/2, bin+=(n%2*i), i*10);
    }
}
