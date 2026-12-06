package Recursion;

public class ReverseArr {
    static void main() {
        int[] arr={1,5,6,8,10,26,34,1,0,2};
        revese(arr,0,arr.length-1);
        for (int ele:arr){
            System.out.print(ele +" ");
        }
    }
    public static void revese(int[] arr,int lo,int hi){
        if(lo>hi) return;
        int temp = arr[lo];
        arr[lo]=arr[hi];
        arr[hi]=temp;
        revese(arr, lo+1, hi-1);
        return;
    }
}
