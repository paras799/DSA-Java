package PatternPrinting;

import java.util.Scanner;

public class StarPlus {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows : ");
        int rows = sc.nextInt();

        System.out.print("Enter columns : ");
        int cols = sc.nextInt();

        int midrow = (rows%2==0?rows/2:rows/2+1);
        int midcols = (cols%2==0?cols/2:cols/2+1);

        System.out.println(midcols +" "+ midrow);

        for (int i = 1; i <= rows; i++) {
            for (int j=1;j<=cols;j++){

                if(i==midrow||j==midcols) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
