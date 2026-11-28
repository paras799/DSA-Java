package Loops;

import java.util.Scanner;

// 1234
// 4   4
// 3    43
// 2    432
public class ReverseNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int revNum=0;
      while (num!=0){
          int ld = num%10;
          revNum = ld+ revNum*10;
          num /=10;
      }
        System.out.print("Revese Number is : "+ revNum);
    }
}

