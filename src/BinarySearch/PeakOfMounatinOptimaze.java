package BinarySearch;

public class PeakOfMounatinOptimaze {
    static void main() {
        int[] arr ={0,1,3,3,4,6,7,8,6,5,2,1};
        int size = arr.length;
        int i = 1;
        int j = size-2;
        int mid = -1;
        int peak = -1;
        boolean isPeak = false;

        System.out.println(size);

        while (i<=j){
            mid =(i+j)/2;

            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]){
                isPeak = true;
                peak = mid;
                break;
            } else if (arr[mid]>arr[mid-1]) {
                i=mid+1;
            }
            else {
                j = mid-1;
            }

        }

        if(isPeak){
            System.out.print("Peak element found at : "+ peak +" \n and element is : "+arr[peak]);
        }
        else {
            System.out.println("Peak element not found. ");
        }
    }
}
