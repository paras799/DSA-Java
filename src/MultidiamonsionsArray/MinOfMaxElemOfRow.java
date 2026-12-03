package MultidiamonsionsArray;

public class MinOfMaxElemOfRow {
    static void main() {
        int[][] arr = {{1,15,4},{5,9,7},{8,4,9},{7,5,6}};
        int minOfMax = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int max = 0;
            for (int j = 0; j < arr[0].length; j++) {
                if(arr[i][j]>max) max= arr[i][j];
            }
            if(max<minOfMax) minOfMax=max;
        }

        System.out.println(minOfMax);
    }
}
