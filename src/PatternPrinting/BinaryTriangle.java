package PatternPrinting;

import java.util.Scanner;

public class BinaryTriangle
{
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n =sc.nextInt();

//        for(int i=1;i<=n;i++){
//            int temp = (i%2==0?0:1);
//            for (int j = 1; j <=i ; j++) {
//                System.out.print(temp+" ");
//                if(temp==0) temp=1;
//                else if(temp==1) temp=0;
//                else System.out.print("Something went wrong. ");
//            }
//            System.out.println();
//        }

        for(int i=1;i<=n;i++){
            for (int j = 1; j <=i ; j++) {
                if((i+j)%2==0) System.out.print(1+" ");
                else System.out.print(0+ " ");
            }
            System.out.println();
        }

    }
}
