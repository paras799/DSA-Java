package Loops;

import java.util.Scanner;

public class SumOfNumAndRevrese {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int revNum=0;
        int sum = 0 ;

        while(num!=0){
            int ld =num%10;
            sum +=ld;
            revNum = revNum*10+ld;
            num /=10;
        }

        System.out.println("Sum is : "+sum);
        System.out.print("revese Number is : "+ revNum);
    }
}
