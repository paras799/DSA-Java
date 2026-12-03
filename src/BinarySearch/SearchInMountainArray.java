package BinarySearch;

import java.util.Scanner;

public class SearchInMountainArray {
    static void main(String[] args) {
        int[] arr ={0,1,3,3,4,6,7,8,6,5,2,1};
        int size = arr.length;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        boolean isFound = false;


        int  i = 0;
        int  j = 0;

        while (arr[j]<=arr[j+1]){
            j++;
        }
        int maxIdx =j;

        int mid =-1;
        int idx = -1;
        while (i<=j){
            mid =(i+j)/2;

            if(arr[mid]>n){
                j=mid-1;
            }
            else if(n>arr[mid]){
                i = mid+1;
            }
            else {
                idx = mid;
                isFound = true;
                break;
            }
        }

        if(idx==-1){
            i=maxIdx+1;
            j= size-1;

            while (i<=j){
                mid =(i+j)/2;

                if(arr[mid]>n){
                    j=mid-1;
                }
                else if(n>arr[mid]){
                    i = mid+1;
                }
                else {
                    isFound =true;
                    idx = mid;
                    break;
                }
            }

        }

        if(isFound) System.out.println("Element "+ n +" found at "+idx+" index.");
        else System.out.println("Element not found. ");
    }
}
