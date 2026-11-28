package PatternPrinting;

import java.util.Scanner;

public class BrigdeFinal {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number : ");
        int n = sc.nextInt();

        for (int i = 1; i <=2*n-1 ; i++) {
            System.out.print("* ");
        }
        System.out.println();
        n=n-1;
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=n-i+1 ; j++) {
                System.out.print("* ");
            }

            for (int j = 1; j <=2*i-1 ; j++) {
                System.out.print("  ");
            }

            for (int j = 1; j <=n-i+1 ; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
