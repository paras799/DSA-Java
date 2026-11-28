// Greatest of Three with Ternary
package IfElse;

import java.util.Scanner;

public class GreatestOfThree {
    static void main() {

        Scanner sc = new Scanner(System.in);

        int Arr[] = new int[3];
        for(int i=0;i<=2;i++){
            System.out.print("enter "+i+"th mumber : ");
            Arr[i] = sc.nextInt();
        }

        int ans = Arr[0]>Arr[1] ? Arr[0]>Arr[2]?Arr[0]: Arr[0] : Arr[1]>Arr[2]?Arr[1]:Arr[2];
        System.out.println("Greatest number is : "+ ans);


    }
}
