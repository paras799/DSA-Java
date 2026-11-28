package Methods.BuiltIn;

import java.util.Scanner;

public class GreatestOf3 {
    static void main() {
        Scanner sc = new Scanner(System.in);


            System.out.print("Enter Number : ");
            int x = sc.nextInt();
        System.out.print("Enter Number : ");
        int y = sc.nextInt();
        System.out.print("Enter Number : ");
        int z = sc.nextInt();
        System.out.print("Enter Number : ");
        int z1 = sc.nextInt();

        System.out.println(" Max number is : "+ Math.max(Math.max (z,Math.max(x,y)),z1));

    }
}
