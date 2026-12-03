package MultidiamonsionsArray;

public class ReverseAllRows {
    static void main() {
        int[][] arr = {{1,15,4},{5,9,7},{8,4,9},{7,5,6}};

        int size = arr[0].length;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length/2; j++) {
                int temp = arr[i][j];
                arr[i][j]=arr[i][size-1-j] ;
                arr[i][size-1-j]=temp;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println();

        for (int i = 0; i < arr.length/2; i++) {

            for (int j = 0; j < arr[0].length; j++) {
                int temp = arr[i][j];
                arr[i][j]=arr[arr.length-1-i][j] ;
                arr[arr.length-1-i][j]=temp;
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
