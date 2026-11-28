package PatternPrinting;

import java.util.Scanner;

public class NumberSqaure2 {
    static void main() {
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter Number : ");
        int num =  sc.nextInt();

        for(int i=1;i<=num;i++){
            for (int j=1;j<=num;j++){
                System.out.print(i+ " ");
            }
            System.out.println();
        }
    }
}
