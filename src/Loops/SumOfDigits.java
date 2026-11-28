package Loops;

import java.util.Scanner;

public class SumOfDigits {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int num = sc.nextInt();

        int sum = 0 ;
        while(num!=0){
            sum += (num%10);
            num /=10;
        }

        System.out.print("Sum is : "+ (sum>0?sum:-sum));
    }
}
