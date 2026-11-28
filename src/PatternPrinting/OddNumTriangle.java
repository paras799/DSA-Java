package PatternPrinting;

import java.util.Scanner;

public class OddNumTriangle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n =sc.nextInt();

        for (int i=1;i<=n;i++){
            int temp = 1 ;
            for (int j = 1; j <=i; j++) {
                System.out.print(temp+" ");
                temp+=2;
            }
            System.out.println();
        }

        // Not Working
//        for (int i=1;i<=n;i++){
//
//            for (int j = 1; j <=i; j++) {
//                System.out.print((j%2==0?j+2:j)+" ");
//
//            }
//            System.out.println();
//        }
    }
}
