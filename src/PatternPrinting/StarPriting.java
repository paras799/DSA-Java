package PatternPrinting;

import java.util.Scanner;

public class StarPriting {
    static void main() {
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter row : ");
        int row =  sc.nextInt();

        System.out.print("Enter columns : ");
        int col =  sc.nextInt();

        for (int i =1 ; i <= row ; i++) {
            for (int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
