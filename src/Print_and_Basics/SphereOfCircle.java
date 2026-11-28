package Print_and_Basics;

import java.util.Scanner;

public class SphereOfCircle {
    static void main() {
        double r ;
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter a number : ");
        r = sc.nextDouble();
        double ans = (4/3.0)*3.141592*r*r*r;
        System.out.println("Ans is : "+ ans);
    }
}
