package MultidiamonsionsArray;

public class PrintInSnakePattern {
    static void main() {
        int[][] arr = {{1,15,4,5},{5,9,7,4},{8,4,9,1},{7,5,6,6}};

        for (int i = 0; i < arr.length; i++) {
            if(i%2==0){
                for (int j = 0; j < arr[0].length; j++) {
                    System.out.print(arr[i][j]+ " ");
                }
            }
            else {
                for (int j = arr[0].length-1; j >=0 ; j--) {
                    System.out.print(arr[i][j]+" ");
                }
            }
            System.out.println();
        }
    }
}
