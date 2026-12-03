package MultidiamonsionsArray;

public class ColumnWiseArr {
    static void main() {
        int[][] arr = {{1,15,4},{5,9,7},{8,4,9},{7,5,6}};

        for (int i = 0; i < arr[0].length; i++) {

            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
    }
}
