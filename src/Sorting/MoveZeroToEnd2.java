package Sorting;

public class MoveZeroToEnd2 {
    static void main() {
        int[] arr = {2,0, 10 ,5,6,9,0,10,0};
        int j =0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]!=0){
                if(i!=j){
                    int temp = arr[i];
                    arr[i] =arr[j];
                    arr[j] =temp;

                }
                j++;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
