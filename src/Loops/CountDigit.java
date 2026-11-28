package Loops;

import java.util.Scanner;

public class CountDigit {
    static void main() {
        Scanner sc = new Scanner(System.in);
// 500 50 5
        System.out.print("Enter a Number : ");
        int num = sc.nextInt();
        int count = 0;

        if(num==0) num=1;
        // use != for negativie num
        while(num!=0){
            count++;
            num =num/10;
        }

        System.out.print("Digit of Number is : "+count);

    }
}
