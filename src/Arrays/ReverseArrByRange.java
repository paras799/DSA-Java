package Arrays;

import java.util.Scanner;

public class ReverseArrByRange {
    static void main() {
        int[] arr ={4,5,9,8,6,88,4,10};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter staring index : ");
        int start = sc.nextInt();
        System.out.print("Enter ending index : ");
        int end = sc.nextInt();

        while(start<end){
            int temp = arr[end];
            arr[end] = arr[start];
            arr[start]=temp;
            start++;
            end--;
        }

        for(int ele:arr) System.out.print(ele +" ");
    }
}
