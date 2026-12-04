public class secMinEle {
    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3}, {4, 1, 6}, {2, 8, 9}};
        int min1 = arr[0][0];
        int min2 = Integer.MAX_VALUE;
        
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] < min1) {
                    min2 = min1;
                    min1 = arr[i][j];
                } else if (arr[i][j] > min1 && arr[i][j] < min2) {
                    min2 = arr[i][j];
                }
            }
        }
        System.out.println(min2);
    }
}