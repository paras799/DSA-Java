package PatternPrinting;

import java.util.Scanner;

public class HollowRectangle {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows : ");
        int rows = sc.nextInt();

        System.out.print("Enter columns : ");
        int cols = sc.nextInt();

        for(int i = 1; i<= rows; i++){
            for(int j = 1; j<= cols; j++){
                if((i==1||i== rows)){
                    System.out.print("* ");
                }
                else if(j==1||j== cols) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
