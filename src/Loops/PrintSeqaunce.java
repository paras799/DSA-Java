package Loops;

import java.util.Scanner;
// n = 10
// 1 10 2 9 3 8 ....


public class PrintSeqaunce {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter a number : ");
        int n = sc.nextInt();
        int firstSeqaunce = 1;
        int secondSqaunce = n;

        for (int i = 1; secondSqaunce>=1; i++) {
            if (i % 2 == 0) {
                System.out.println(secondSqaunce--);
            }
            else System.out.println(firstSeqaunce++);

        }
    }
}
