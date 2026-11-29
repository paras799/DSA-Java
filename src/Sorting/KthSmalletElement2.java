package Sorting;

import java.util.Scanner;

public class KthSmalletElement2 {
    static void main() {
        int[] arr = {8,6,99,1,5,23,45,10 };

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter k :");
        int k = sc.nextInt();

        for (int i = 0; i < k; i++) {
           int min = Integer.MAX_VALUE;
           int idx = -1;
            for (int j = i; j < arr.length; j++) {
                if(arr[j]<min){
                    idx = j;
                    min =arr[j];
                }
            }
            int temp = arr[i];
            arr[i] = arr[idx];
            arr[idx] = temp;

        }
        System.out.print(k+"th Smallest Element is : "+ arr[k-1]);
    }
}
