package PatternPrinting;

import java.util.Scanner;

public class NumberSprial {
    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        int temp = n-1;
        // 1 1 1 1
        for (int i = 1; i <=2*n-1 ; i++) {
            for (int j = 1; j <=2*n-1 ; j++) {
                int a =i;
                int b = j;
                if(a>n) a = 2*n-i;
                if(b>n) b = 2*n-j;
                    if(a<b) System.out.print(a+" ");
                    else System.out.print(b+" ");
                    }


            System.out.println();
        }

    }
}
