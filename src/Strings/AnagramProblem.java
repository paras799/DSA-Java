package Strings;

import java.util.Arrays;

public class AnagramProblem {

    public static  boolean checkAnagram(StringBuilder s1,StringBuilder s2){
        if(s1.length()!=s2.length()) return false;
        char[] chArr1 = s1.toString().toCharArray();
        char[] chArr2 = s2.toString().toCharArray();

        Arrays.sort(chArr1);
        Arrays.sort(chArr2);
        System.out.println(chArr1);
        System.out.println(chArr2);
//
//        for (int i = 0; i < chArr1.length; i++) {
//            if(chArr1[i]!=chArr2[i]) return false;
//        }
//        Not working
//        if(chArr1.equals(chArr2)) return true;

        // Not guarntee
//        int sum1 = 0;
//        int sum2 =0;
//        for (int i = 0; i < s1.length(); i++) {
//            sum1 += ((int)(s1.charAt(i)));
//            sum2 += ((int)(s2.charAt(i)));
//        }
//        if(sum1==sum2) return true;

        return true;
    }
    static void main() {
        StringBuilder sb1 = new StringBuilder("slient");
        StringBuilder sb2 = new StringBuilder("listen");

        boolean isAnagram = checkAnagram(sb1,sb2);

        if(isAnagram) System.out.println("Valid anagram.");
        else System.out.println("Invalid anagram");

    }

}
