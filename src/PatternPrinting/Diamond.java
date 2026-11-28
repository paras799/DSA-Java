package PatternPrinting;

import java.util.Scanner;

// 5 5-0 = 5
// 6 6-3 = 3
// 7 7-6  = 1
public class Diamond {
    static void main() {
        Scanner sc = new Scanner( System.in );
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        int temp = 1;
        int temp2 = 0;

        for (int i = 1; i <=2*n-1 ; i++) {
            if(i<=n) {
                for (int j = 1; j <= n - i; j++) {
                    System.out.print("  ");
                }
                for (int j = 1; j <= 2 * i - 1; j++) {
                    System.out.print("* ");
                }
            }
            else if(i>n){
                for (int j = 1; j <= temp; j++) {
                    System.out.print("  ");

                }
                for (int j = 1; j <= i-temp2; j++) {
                    System.out.print("* ");
                }
                temp++;
                temp2 +=3;
                }
            System.out.println();
        }
    }
}
