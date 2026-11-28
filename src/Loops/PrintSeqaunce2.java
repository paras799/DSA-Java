package Loops;

import java.util.Scanner;

// 1 10 2 9 3 8
// 11 = sum
// odd i
// even i+ 9 =10 (n)
// 10
//  2 2+ 8= 10
// i-10+1 = reminder
public class PrintSeqaunce2 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter a number : ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(i);
            System.out.println(n-i+1);
        }

    }
}
