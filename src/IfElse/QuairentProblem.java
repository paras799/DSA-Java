package IfElse;

import java.util.Scanner;

public class QuairentProblem {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x , y;
        System.out.print("Enter X conrdinate : ");
        x = sc.nextInt();

        System.out.print("Enter Y conrdinate : ");
        y= sc.nextInt();

        if(x==0 && y==0) System.out.println("Origin ");
        else if (x==0) System.out.println("Y-axis");
        else if (y==0) System.out.println("X-axis");
        else if (x>0 && y>0) System.out.println("1st Quarand ");
        else if (x<0 && y>0) System.out.println("2nd Quarand ");
        else if (x<0 && y<0) System.out.println("3rd Quarand ");
        else if (x>0 && y<0) System.out.println("4th Quarand ");
    }
}
