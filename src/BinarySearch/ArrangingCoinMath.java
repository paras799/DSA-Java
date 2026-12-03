package BinarySearch;

import java.util.Scanner;

public class ArrangingCoinMath {

    public  static  int sqrt(int n){
        int i = 1;
        int j = n;
        int mid = -1;
        int idx=-1;

        while (i<=j){
            mid = i+(j-i)/2;

            if(mid*mid == n) return mid;
            else if (mid*mid <= n) {
                idx = mid;
                i = mid+1;
            }
            else j=mid-1;
        }
        return idx;

    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();


        int k = (sqrt(8*n+1)-1)/2;

        System.out.println(k);
    }
}
