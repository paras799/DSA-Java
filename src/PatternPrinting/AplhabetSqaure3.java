package PatternPrinting;

import java.util.Scanner;

public class AplhabetSqaure3 {
    static void main() {
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter Number : ");
        int num =  sc.nextInt();

        for(int i=1;i<=num;i++){
            for (int j=1;j<=num;j++){
                System.out.print((char)(i+64)+ " ");
            }
            System.out.println();
        }
    }
}
