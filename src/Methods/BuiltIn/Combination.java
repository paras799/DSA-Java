package Methods.BuiltIn;

import java.util.Scanner;

public class Combination {
    public static int Fact(int n){
        int ans=1;
        for (int i = 1; i <=n ; i++) {
            ans*=i;
        }
        return ans;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N : ");
        int n =sc.nextInt();

        System.out.print("Enter R : ");
        int r =sc.nextInt();

        int ans = Fact(n)/(Fact(r)*Fact(n-r));
        System.out.print("Combination of "+n+" and "+r+" is " +ans);

    }
}
