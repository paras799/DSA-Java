package PatternPrinting;

import java.util.Scanner;

// 1    5  i+j=n+1  j= 6-1 =5
//  2  4            j = 6-2
//   3
//  2  4
public class StarCross {
    static void main() {
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter n :" );
        int n = sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j==i || j == n-i+1 ) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
