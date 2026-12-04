public class maxArray {
    public static void main(String[] args) {
        int[] arr={9,2,5,6,18};
        int max = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max)
                max=arr[i];
        }
        System.out.println(max);
    }
}
