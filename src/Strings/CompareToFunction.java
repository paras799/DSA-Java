package Strings;

import java.util.Scanner;

public class CompareToFunction {

    public static int compareTo(String s1, String s2){
        for (int i = 0; i<s1.length()|| i<s2.length(); i++) {
            if(s1.charAt(i)==s2.charAt(i)){ return 0;}
            else if (s1.length()<=i) {
                return 0-s2.charAt(i);
            } else return s1.charAt(i) - s2.charAt(i);
        }
        return -1;
    }

    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st string : ");
        String s1 = sc.nextLine();
        System.out.print("Enter 2nd string : ");
        String s2 = sc.nextLine();

        int ans = compareTo(s1,s2);
        System.out.println(ans);
    }
}
