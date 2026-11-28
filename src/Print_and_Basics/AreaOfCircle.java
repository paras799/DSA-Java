package Print_and_Basics;

import java.util.Scanner;

public class AreaOfCircle {
    static void main() {
        Scanner sc = new Scanner(System.in);

        double r ;

        System.out.print("Enter a number : ");
        r= sc.nextDouble();
        double ans = 3.141592*r*r;
        System.out.print("Ans is : ");

        System.out.println(ans);
    }
}
