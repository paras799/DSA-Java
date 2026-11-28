package PatternPrinting;

import java.util.Scanner;
// Not Working
public class Bridge {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n =  sc.nextInt();
        int nsp = 0;
        int nst = n;


        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=2*n-1 ; j++) {

                if(j<=n){
                    for (int k = 1; k <=nst ; k++) {
                        System.out.print("* ");
                    }
                    for (int k = 1; k <=nsp ; k++) {
                        System.out.print("  ");
                    }
                }
                else if (j>n) {
                    for (int k = 1; k <=nsp-1 ; k++) {
                        System.out.print("  ");
                    }
                    for (int k = n+1; k <=2*n-1 ; k++) {
                        System.out.print("* ");
                    }
                }

                nsp++;
                nst--;
            }
            System.out.println();
        }

    }
}
