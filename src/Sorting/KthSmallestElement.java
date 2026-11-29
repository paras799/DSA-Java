package Sorting;

import java.util.Arrays;
import java.util.Scanner;

public class KthSmallestElement {
    static void main() {
        int[] arr = {8,6,99,1,5,23,45,10 };

        Arrays.sort(arr);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();

        System.out.print(n+"th smallest element of array is : "+ arr[n-1]);
    }
}
