package Strings;

import java.util.Scanner;

public class StringBasics {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String : ");
        String s = sc.next();
        System.out.print("enter 2nd string : ");
        String s2 = sc.nextLine();
        System.out.println(s2);
        System.out.println();


        System.out.println(s.charAt(4));
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());
        System.out.print("Enter char to find index : ");
        String ch = (sc.next());
        System.out.println("First index : "+s.indexOf(ch));
        System.out.println("Last index : "+s.lastIndexOf(ch));

        System.out.println();

        System.out.println(s.contains(ch));
        System.out.println(s.startsWith("paras"));
        System.out.println(s2.endsWith("rathod"));
    }
}
