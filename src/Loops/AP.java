package Loops;

import java.util.Scanner;

public class AP {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a : ");
        int a = sc.nextInt();
        System.out.print("Enter d : ");
        int d = sc.nextInt();

        System.out.print("Enter number of terms (n): ");
        int n = sc.nextInt();

        for(int i =a;i<=n;i++){

            System.out.print(a+" ");
            a+=d;

        }
    }
}
