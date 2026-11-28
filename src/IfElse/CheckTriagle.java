package IfElse;

import java.util.Scanner;

public class CheckTriagle {
    static void main() {
    int Arr[] = new int[3];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<=2;i++){
            System.out.println("enter length of "+i+"th Side : ");
            Arr[i] = sc.nextInt();
        }

        if(Arr[0]+Arr[1]>Arr[2] && Arr[1]+Arr[2] > Arr[0] && Arr[2]+Arr[0]>Arr[1]){
            System.out.println("Valid Traigle. ");
        }
        else{
            System.out.println("Invalid Traigle.");
        }
    }
}
