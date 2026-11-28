package Arrays;

import java.util.Scanner;
// temp = 4 88
//n= 2
// i 1 to 5
//
public class RotateArray {
    static void main() {
        int[] arr = {4,88,90,66,32,10};
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter rotation number : ");
        int n = sc.nextInt();
        int[] temp = new int[n];

        for (int i = 0; i <arr.length ; i++) {
           if(i<n) temp[i] = arr[i];
           else arr[i-n] = arr[i];
        }

        int temp2= 0;
        for (int i =arr.length-n;i<arr.length;i++ ){
            arr[i] = temp[temp2];
            temp2++;
        }

        for(int ele: arr){
            System.out.print(ele+" ");
        }
    }
}
