package Sorting;

public class MoveZeroToEnd {
    static void main() {
        int[] arr ={-2,5,0,10,8,0,2,0};

        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j <arr.length -1-i; j++) {
                if(arr[j]==0){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for (int i = 0; i <arr.length; i++) {
            System.out.print(arr[i] +" ");
        }
    }
}
