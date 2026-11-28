package Print_and_Basics;
import  java.util.Scanner;

public class SimpleInterest {
    static void main() {
        double p ,r;
        int t;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount : ");
        p = sc.nextDouble();
        System.out.print("Enter rate of intrest :");
        r = sc.nextDouble();
        System.out.print("Enter tenaure : ");
        t = sc.nextInt();

        double si = p*r*t/100;
        System.out.println("Simple intrest is : "+ si);

    }
}
