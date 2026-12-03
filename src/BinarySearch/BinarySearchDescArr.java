package BinarySearch;

import java.util.Scanner;

public class BinarySearchDescArr {
    static void main() {
        int[] arr = {10,10,8,6,5,5,5,3,2,1,0};

        int size = arr.length;
        int i = 0;
        int j = size-1;
        int mid = -1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        boolean isFound = false;

        while (i<=j){
            mid = (i+j)/2;
            if(arr[mid]>n){
                i = mid+1;
            } else if (n>arr[mid]) {
                j=mid-1;
            }
            else {
                isFound = true;
                System.out.print("Element "+n+" found at "+mid+" index.");
                break;
            }
        }
       if(!isFound) System.out.print("Element not found.");
    }
}
