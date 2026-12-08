package Sorting;

public class CycleSort {
    static void main() {
        int[] arr ={3,1,5,2,7,0,4,6,10};

        int i =0;
        while (i<arr.length){
            if(arr[i]==i) i++;
            else{
                int idx = arr[i];
                int temp = arr[idx];
                arr[idx] = arr[i];
                arr[i] =temp;
            }
        }
        for (int ele : arr) System.out.println(ele);
    }
}
