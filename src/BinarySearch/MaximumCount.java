package BinarySearch;

public class MaximumCount {
    static void main() {
        int[] arr ={-3,-2,-1,-1,-1000,0,1,2,3};
        int i = 0;
        int j = arr.length-1;
        int mid =-1;
        int minIdx = -1;
        int maxIdx = -1;

        // For Negative count
        while ((i <= j)) {
            mid=(i+j)/2;
            if(arr[mid]>=0){
                j=mid-1;
            } else if (arr[mid]<0 && arr[mid+1]>=0) {
                minIdx = mid;
                break;
            }
            else {
                i=mid+1;
            }
        }

        // for postive count

        i = 0;
        j = arr.length-1;

        while (i<=j){
            mid = (i+j)/2;

            if(arr[mid]<=0) i = mid+1;
            else if (arr[mid]>0 && arr[mid-1]<=0) {
                maxIdx = mid;
                break;
            }
            else j=mid-1;
        }

        int negNumCount = minIdx+1;
        int posNumCount =  arr.length-maxIdx;
        System.out.println("Total No. of Postivie element count is : "+posNumCount);
        System.out.println("Total No. of Negative element count is : "+negNumCount);
    }
}
