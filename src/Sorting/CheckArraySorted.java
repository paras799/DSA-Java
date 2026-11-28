package Sorting;

public class CheckArraySorted {
    static void main() {
        int[] arr = {1,1,2,6,10,50,5};
        boolean flag = true;

        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i]>arr[i+1]){
                flag = false;
                System.out.print("Array is not stored. ");
                break;
            }
        }

        if(flag) System.out.print("Array is sorted.");

    }
}
