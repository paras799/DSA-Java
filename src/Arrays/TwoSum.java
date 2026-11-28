package Arrays;

import java.util.Scanner;

public class TwoSum {
    static void main() {

        int[] arr ={4,5,9,0,4,1,8};
        System.out.print("Enter Number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < arr.length ; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]+arr[j]==n){
                    System.out.println("Number of Array are : "+i+" And "+j);
                }
            }
        }
    }
}
