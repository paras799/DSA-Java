package MultidiamonsionsArray;

public class SumOfMaxRow {
    static void main() {
        int[][] arr = {{1,23,4},{5,9,7},{8,4,9}};

        int max= 0;
        int idx= -1;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr.length; j++) {
                sum+=arr[i][j];
            }
            if(sum>max) {max=sum;
            idx = i;
            }
        }
        System.out.println(max);
        System.out.println(idx);
    }
}
