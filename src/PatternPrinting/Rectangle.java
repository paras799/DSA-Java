package PatternPrinting;

import java.util.Scanner;

public class Rectangle {
    static void main() {
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter row : ");
        int row =  sc.nextInt();

        System.out.print("Enter columns : ");
        int col =  sc.nextInt();

        for (int i = 0; i < row ; i++) {
            for (int j=0;j<col;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
