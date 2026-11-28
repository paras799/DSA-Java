package Print_and_Basics;

import java.util.Scanner;

public class SquareOfNumber {
    static void main() {
        int num ;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        num = sc.nextInt();

        int ans = num*num;
        System.out.print("Ans is : "+ ans );

    }
}
