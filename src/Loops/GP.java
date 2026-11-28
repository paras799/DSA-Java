package Loops;

import java.util.Scanner;

public class GP {
    static void main() {

        int a,r;
        Scanner sc = new Scanner(System.in);

        System.out.print("enter a : ");
        a= sc.nextInt();
        System.out.print("enter r : ");
        r= sc.nextInt();
        System.out.print("enter no of terms (n) : ");
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.print(a+" ");
            a*=r;
        }
    }
}
