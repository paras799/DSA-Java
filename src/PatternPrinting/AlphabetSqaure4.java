package PatternPrinting;

import java.util.Scanner;

public class AlphabetSqaure4 {
    static void main() {
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter Number : ");
        int num =  sc.nextInt();

        for(int i=1;i<=num;i++){
            for (int j=1;j<=num;j++){
                if(i%2==0){
                    System.out.print((char)(i+64)+" ");
                }
                else System.out.print((char)(i+96)+" ");
            }
            System.out.println();
        }
    }
}
