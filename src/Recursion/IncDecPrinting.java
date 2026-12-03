package Recursion;

import java.util.Scanner;

public class IncDecPrinting {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();

        incDec(n);
    }

    public static void incDec(int n){
        if(n==0) return;
        System.out.print(n+ " ");
        incDec(n-1);

        if(n!=1) System.out.print(n+ " ");
    }
}
