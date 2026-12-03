package BinarySearch;

import java.util.Scanner;

public class ElementSearchInRotateArr {
    static void main() {
        int[] arr ={5,6,7,8,9,10,1,2,3,4};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        int max = -1;
        int i=0;
        int j = arr.length-1;
        int mid = -1;
        int ans =-1;
        boolean isFound = false;

      while (arr[i]>=arr[j]){
          mid = (i+j)/2;

          if(arr[mid]>arr[mid+1]){
              max =mid;
              break;
          }

          if(arr[i]<arr[mid]){
              i = mid+1;
          }
          else {
              j = mid-1;
          }
      }

        i = 0;
        j = max;

        while (i<=j){
            mid =(i+j)/2;

            if(arr[mid]==n){
                isFound = true;
                ans =mid;
                break;
            } else if (arr[mid]>n) {
               j=mid-1;
            }
            else {
                i=mid+1;
            }
        }

        if(isFound==false){
            i = max+1;
            j = arr.length-1;


            while (i<=j){
                mid =(i+j)/2;

                if(arr[mid]==n){
                    isFound = true;
                    ans =mid;
                    break;
                } else if (arr[mid]>n) {
                    j=mid-1;
                }
                else {
                    i=mid+1;
                }
            }

        }

        if(isFound) System.out.println("Element found at : "+ ans);
        else System.out.println("Element not found.");
    }
}
