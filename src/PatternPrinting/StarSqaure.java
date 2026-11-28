package PatternPrinting;

import java.util.Scanner;

public class StarSqaure {
    static void main() {
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter row and column : ");
        int lines =  sc.nextInt();

        for(int i=0;i<lines;i++){
            for (int j=0;j<lines;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
