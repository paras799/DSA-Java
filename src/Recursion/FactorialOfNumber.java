package Recursion;

import java.util.Scanner;

public class FactorialOfNumber {
    static int n = 5;
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        System.out.println(fact(n));
    }
    public static int fact(int n){
//       if(n==1) return 1;
//       return fact(n-1)*n;
        return (n<=1)?1: fact(n-1)*n;
    }
}
