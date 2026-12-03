package BinarySearch;

import java.util.Scanner;

public class FirstOccrranceOfArr {
    static void main() {
        int[] arr ={1,2,4,4,4,5,5,5,5,6,8,10,10};
        int size =arr.length;
        System.out.println(size);
        int i = 0;
        int j = size-1;
        int mid = -1 ;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n =  sc.nextInt();
        int idx = -1;

        while (i<=j){
            mid = (i+j)/2;

            if(n>arr[mid]){
                i = mid+1;
            }
            else if(n<arr[mid]){
                j = mid-1;
            }
            else {
                idx = mid;
                j = mid-1;
            }
        }

        System.out.print("First Ocuurnace of element "+n+" is : "+ idx);
    }
}
