package Loops;

import java.util.Scanner;
// 5 6
public class APowerB {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int base ,exp;

        System.out.print("Enter base : ");
        base =sc.nextInt();

        System.out.print("Enter exp : ");
        exp =sc.nextInt();

        int ans =1;

        for (int i = 1; i <=exp; i++) {
            ans *=base;
        }
        System.out.print("Ans is : "+ ans);
    }
}
