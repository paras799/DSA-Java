package BinarySearch;
// Not Optimized

public class PeakOfMountainArr {
    static void main() {
        int[] arr ={0,1,3,3,4,6,7,8,6,5,2,1};
        int size = arr.length;
        int i = 1;
        int peak = -1;
        boolean isPeak = false;

        while (isPeak==false){
            if (arr[i]>arr[i+1] && arr[i]>arr[i-1]){
                isPeak = true;
                peak = i;
            }
            i++;
        }
//
//        while (arr[i]>=arr[i-1] && arr[i]<=arr[i+1]){
//            peak = i;
//            i++;
//        }

        System.out.print("Peak element found at : "+peak);
    }
}
