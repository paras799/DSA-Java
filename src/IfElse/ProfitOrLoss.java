package IfElse;

import java.util.Scanner;

public class ProfitOrLoss {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Cost Price : ");
        double CP = sc.nextDouble();

        System.out.print("Enter Sell Price : ");
        double SP = sc.nextDouble();

        if(SP-CP>0){
            double profit = SP-CP;
            System.out.println("Profit is : "+ (profit));
            System.out.println("Profit Per: "+(profit*100/SP) );
        } else if (SP==CP) {
            System.out.println("No Profit No Loss ");

        }
        else {
            double loss = SP-CP;
            System.out.println("Loss is : "+ (loss));
            System.out.println("Loss Per: "+(loss*100/CP) );
        }
    }
}
