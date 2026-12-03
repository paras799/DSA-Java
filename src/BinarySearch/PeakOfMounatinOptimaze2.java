package BinarySearch;

public class PeakOfMounatinOptimaze2 {
    static void main() {
        int[] arr ={0,1,3,3,4,6,7,8,15,96,5,2,1};
        int  i = 0;
        int j = arr.length;
        int mid = -1;
        while (i<j){
            mid = (i+j)/2;

            if(arr[mid]>arr[mid+1]) j = mid;
            else i = mid+1;
        }
        System.out.print("Peak element fount at : "+i +" index + and element is : "+arr[i] );
    }
}
