package BinarySearch;

import java.util.Scanner;

public class FloorSqart {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number : ");
        int n = sc.nextInt();
        int idx = -1;

        // Brute Force Sol
        // TC  = O(sqrt(n))
//        for (int i = 1; i <=n ; i++) {
//           if(i*i<=n){
//               idx = i;
//           }
//           else break;
//        }



        // Optimized

        int i = 1;
        int j = n;
        int mid = -1;

        while (i<=j){
            mid= i + (j-i)/2;

             if(mid<=n/mid){
                 idx = mid;
                 i = mid+1;
             }
             else {
                 j = mid-1;
             }
        }

        System.out.println("Floor Sqrt of number "+n+" is : "+ idx);
    }
}
