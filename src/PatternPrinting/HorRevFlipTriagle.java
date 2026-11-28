package PatternPrinting;

import java.util.Scanner;

public class HorRevFlipTriagle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();

     for (int i=1;i<=n;i++){
         for(int j=5;j>=i;j--){
             System.out.print(j +" ");
         }
         System.out.println();
     }
    }
}
