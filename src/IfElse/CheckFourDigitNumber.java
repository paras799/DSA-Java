package IfElse;

import java.util.Scanner;

public class CheckFourDigitNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();

//        for(int i=0;i<=3;i++){
//            if(num==0) { num++; break;}
//            num=num/10;
//
//        }
//        if(num==0){
//            System.out.println("number has 4 digit.");
//        }
//        else {
//            System.out.println("number has not 4 digit.");
//
//        }

        // Sol 2
        if(num>999 && num<10000){
            System.out.println("number has 4 digit.");}
        else   System.out.println("number has not 4 digit.");
    }
}
