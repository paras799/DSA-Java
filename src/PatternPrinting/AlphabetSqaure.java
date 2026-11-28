package PatternPrinting;

import java.util.Scanner;

public class AlphabetSqaure {
    static void main() {
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter Number : ");
        int num =  sc.nextInt();

        for(int i=1;i<=num;i++){
            for (int j=65;j<num+65;j++){
                System.out.print((char)j+ " ");
            }
            System.out.println();
        }
    }
}
