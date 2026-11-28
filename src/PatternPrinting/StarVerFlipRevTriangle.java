package PatternPrinting;

import java.util.Scanner;

public class StarVerFlipRevTriangle {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number : ");
        int n = sc.nextInt();

        for (int i = 1; i <=n ; i++) {
            for (int k=2;k<=i;k++){
                System.out.print("  ");
            }

            for (int j = 1; j<=n-i+1 ; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

    }
}
