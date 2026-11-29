package Sorting;

public class InstertionSort {
    static void main() {
        int[] arr ={4,0,20,9,1,3,6};


        for (int i = 1; i < arr.length; i++) {
           int j = i;
           while ( j>0 && arr[j]<arr[j-1]){
               int temp = arr[j];
               arr[j] = arr[j-1];
               arr[j-1] = temp;
               j--;
           }
        }

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
