package PatternPrinting;

import java.util.Scanner;

public class HorRevAlphaTriagle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();

        for (int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print((char)(i+64) +" ");
            }
            System.out.println();
        }
    }
}
