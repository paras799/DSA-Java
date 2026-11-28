package Loops;

import java.util.Scanner;

public class FactorialOfNumber {
    static void main() {

        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num =sc.nextInt();
        int ans = 1;
        // 5! = 5*4*3*2*1

//        while (num>=1){
//            ans *=num--;
//
//        }

        for (int i = 1; i <=num; i++) {
            ans*=i;
            // for all number factor till input num
//            System.out.println("Ans is : "+ ans );

        }
        System.out.println("Ans is : "+ ans );
    }
}
