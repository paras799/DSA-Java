package IfElse;

import java.util.Scanner;

public class IntegerChecking {
    static void main() {
        double num ;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        num = sc.nextDouble();
//        int checkNum =(int) num/1;
//
//        if(checkNum!=num) System.out.println("Number is not Interger. ");
//        else System.out.println("Number is Interger. ");

        if(num%1==0) System.out.println("Number is an int. ");
        else System.out.println("Number is not an int. ");
    }
}
