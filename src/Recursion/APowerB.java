package Recursion;

import java.util.Scanner;

public class APowerB {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base : ");
        int b = sc.nextInt();

        System.out.print("Enter exp : ");
        int exp = sc.nextInt();

        System.out.println(pow(b,exp));
    }

    public static int pow(int b,int exp){
        if(exp==1) return b;
        int call =  pow(b,exp/2)*pow(b,exp/2);
        return (b%2==0)? call:call*b ;
    }
}
