public class secMaxEle {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3 }, { 4, 9, 6 }, { 7, 8, 9 } };
        int max1 = arr[0][0];
        int max2 = Integer.MIN_VALUE;
        
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > max1) {
                    max2 = max1;
                    max1 = arr[i][j];
                } else if (arr[i][j] < max1 && arr[i][j] > max2) {
                    max2=arr[i][j];
                }
            }
        }
        System.out.println(max2);
    }
}