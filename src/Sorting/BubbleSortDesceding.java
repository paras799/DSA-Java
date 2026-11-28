package Sorting;

public class BubbleSortDesceding {

    static void main() {
        int[] arr = {10,5,6,8,9,0,22,50};

        // 10 6 8 9 5 22 50 0
        //
        for (int i = 0; i < arr.length-1; i++) {
            boolean isSorted = true;
            for (int j = 0; j < arr.length-1-i; j++) {
                if(arr[j+1]>arr[j]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                isSorted = false;
                }
            }
            if(isSorted) break;

        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
