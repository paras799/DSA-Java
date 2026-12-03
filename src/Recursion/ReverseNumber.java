package Recursion;

import java.util.Scanner;

public class ReverseNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();

// 123
        // 30 + 21
        // 30 + 20 +
    }

    public static int reverse(int n){
        if(n==0) return 0;
        return (n%10*10)+(n/10);
    }
}
