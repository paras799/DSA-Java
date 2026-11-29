package Sorting;

public class SelectionSortLargest {
    static void main() {
        int[] arr = {20,5,6,88,10,2,50 };
        int size = arr.length-1;
        for (int i = size; i >0 ; i--) {
            int largest = Integer.MIN_VALUE;
            int idx = -1;

            for (int j = i; j >=0; j--) {
                if(largest<arr[j]){
                    largest = arr[j];
                    idx = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[idx];
            arr[idx] = temp;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }

    }
}
