package PatternPrinting;

import java.util.Scanner;

public class HorizonalFlipTriagle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();

//        for (int i=1;i<=n;i++){
//            for (int j=n;j>=i;j--){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        for (int i=1;i<=n;i++){
            for (int j=1;j<=n-i+1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
