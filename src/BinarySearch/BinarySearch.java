package BinarySearch;

import java.util.Scanner;

public class BinarySearch {

    static void main() {
        int[] arr ={0,2,8,10,40,40,40,66,89,100,120,400};
        int i = 0;
        int j = arr.length;
        System.out.println(j);
        int mid = -1;
        boolean isFound = false;
        int idx =-1;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();

        while (i<=j){
             mid = (i+j)/2;

            if(n==arr[mid]){
                idx = mid;
                isFound = true;
                while (arr[idx-1]==arr[idx]){
                    idx--;
                }
                break;
            } else if (n>arr[mid]) {
                i = mid+1;
            }
            else {
                j = mid-1;
            }

        }
            if(isFound){
                System.out.print("Element found at "+idx+" index. ");
            }
            else {
                System.out.print("Element not found. ");
            }
    }
}
