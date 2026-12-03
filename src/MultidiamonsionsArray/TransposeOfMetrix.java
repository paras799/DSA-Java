package MultidiamonsionsArray;

public class TransposeOfMetrix {
    static void main() {
        int[][] arr = {{1, 15, 4, 5}, {5, 9, 7, 4}, {8, 4, 9, 1}, {7, 5, 6, 6}};


        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println();

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j <i ; j++) {

                    int temp = arr[i][j];
                    arr[i][j] = arr[j][i];
                    arr[j][i]=temp;

            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
}
