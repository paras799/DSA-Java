package IfElse;

import java.util.Scanner;

public class MinimumOfThree {
    static void main() {
        Scanner sc = new Scanner(System.in);

        int Arr[] = new int[3];
        for(int i=0;i<=2;i++){
            System.out.print("enter "+i+"th mumber : ");
            Arr[i] = sc.nextInt();
        }

        // Sol 1
        if(Arr[0]<Arr[1] && Arr[0] <Arr[2]) System.out.println(Arr[0] +" is Minimnum.");
        else if(Arr[1]<Arr[0] && Arr[1] <Arr[2]) System.out.println(Arr[1] +" is Minimnum.");
        else System.out.println(Arr[2] +" is Minimnum.");
    }
}
