package BinarySearch;

import java.util.ArrayList;
import java.util.Scanner;
public class FirstAndLastOccuranceOfArr {
    static void main() {
        int[] arr ={1,1,5,6,7,7,7,7,8,9,10};

        int[] ans  = new int[2];

        int size =arr.length;
        int i = 0;
        int j = arr.length-1;
        int mid = -1;
        int fo = -1;
        int lo = -1;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();

        while (i<=j){
            mid = (i+j)/2;

            if(arr[mid]>n){
                j=mid-1;
            }

            else if (n>arr[mid]) {
                i=mid+1;
            }

            else {

                fo = mid;
                j= mid-1;

//                int t1 = mid;
//                int t2 = mid+1;

//                while (arr[t1]==arr[mid] && t1>0) t1--;
//                while (arr[t2]==arr[mid]&& t2>0) t2++;
//                ans[0] = t1;
//                ans[1] = t2-1;
//                System.out.println(t1+1);
//                System.out.println(t2-1);
//                break;
            }
        }
        i=0;
        j=size-1;

        while (i<=j){
            mid = (i+j)/2;

            if(arr[mid]>n){
                j=mid-1;
            }

            else if (n>arr[mid]) {
                i=mid+1;
            }

            else {
                lo = mid;
                i= mid+1;
            }
        }

        ans[0] = fo;
        ans[1] = lo;
        System.out.print("First index of ele is : "+ans[0]+" and last index is : "+ans[1]);
    }
}
