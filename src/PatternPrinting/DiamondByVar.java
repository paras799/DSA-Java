package PatternPrinting;

import java.util.Scanner;

public class DiamondByVar {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        int nsp = n-1; // 3
        int nst = 1;   // 1

        for (int i = 1; i <=2*n-1 ; i++) {

                for (int j = 1; j <=nsp ; j++) {
                    System.out.print("  ");
                }
                for (int j = 1; j <=nst ; j++) {
                    System.out.print("* ");
                }
            if(i<=n-1){
                nsp--;
                nst+=2;
            }
            else {
                nsp++;
                nst-=2;
            }
            System.out.println();
        }

    }
}
