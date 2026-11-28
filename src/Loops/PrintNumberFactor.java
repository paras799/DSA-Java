package Loops;

import java.util.Scanner;

public class PrintNumberFactor {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();

//        for (int i = 1; i <=num ; i++) {
//            if(num%i==0) System.out.println(i);
//        }
//
        // Optimize version
        for (int i = 1; i <Math.sqrt(num) ; i++) {
            if (num % i == 0) {
                System.out.println(i);
                System.out.println(num/i);
            }
        }


    }
}
