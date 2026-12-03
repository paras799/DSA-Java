package Strings;
import java.lang.String;
import java.util.Scanner;

public class CountVowels {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String : ");
        String s = sc.nextLine();
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch=='a'||ch =='e'|| ch =='i'||ch=='o' ||ch=='u') count++;
        }

        System.out.println("Total number of vowel is : "+ count);
    }
}
