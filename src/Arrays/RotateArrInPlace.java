package Arrays;

import java.util.Scanner;

public class RotateArrInPlace {
    public static void reverse(int[] arr,int i,int j){
      while (i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter d : ");
        int d = sc.nextInt();

        int[] arr ={ 4,55,6,98,20,1};
        d%=arr.length;

        reverse(arr,0,d-1);
        reverse(arr,d,arr.length-1);
        reverse(arr,0,arr.length-1);

        for (int i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+" ");
        }

    }
}
