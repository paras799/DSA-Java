package BinarySearch;

import java.util.Scanner;
// edge cases problem .

public class FloorInSortedArr {
    static void main() {
        int[] arr ={1,5,6,8,9,10,10,22,50};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();

        int mid = -1;
        int i = 0;
        int j =arr.length-1;
        int idx = -1;

        while (i<=j){
            mid = (i+j)/2;

            if(arr[mid]>n) j = mid-1;
            else if (arr[mid]<=n) {
                idx= mid;
                i = mid+1;
            }

//            if(arr[mid]==n) {j =mid;break;}
//            else if(arr[mid]>n) j = mid-1;
//            else i = mid+1;
        }

        System.out.println("Floor element of "+n+" is at : "+idx +" index.");
        System.out.println("Element is : "+arr[idx]);

    }
}
