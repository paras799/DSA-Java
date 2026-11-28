package Loops;

import java.util.Scanner;

public class CompositeNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        boolean flag = false;

        for (int i = 2; i <Math.sqrt(num) ; i++) {
            if(num%i==0){
                flag= true;
                break;
            }
        }

        if(flag) System.out.println("Number is composite. ");
        else System.out.println("Number is prime. ");
    }
}
