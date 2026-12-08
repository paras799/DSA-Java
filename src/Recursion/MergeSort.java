package Recursion;

public class MergeSort {
    static void main() {
        int[] arr ={5,4,8,9,10,2,6,3,1,0};

    }
    public static void mergeSort(int[] arr){
        int n =arr.length;
        int[] t1 = new int[n/2];
        int[] t2 = new int[n+(n/2)];
        int idx=0;

        for (int i = 0; i < t1.length; i++) {
            t1[i] = arr[idx];
            idx++;
        }
        for (int i = 0; i < t2.length; i++) {
            t2[i] = arr[idx];
            idx++;
        }

        mergeSort(t1);
        mergeSort(t2);

    }
    public static void merge(int[] t1,int[] t2){
        int i = 0;
        int j = 0;

    }
}
