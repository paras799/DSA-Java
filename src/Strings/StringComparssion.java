package Strings;

public class StringComparssion {
    static void main() {
        String s = "aaabbddppptkk";
        int i = 0;
        int j = 0;
        String ans = "";
        while (j<s.length()){
            while (j<s.length() && s.charAt(i)==s.charAt(j)) j++;
            int count = j-i;
            ans =ans+ s.charAt(i)+count;
            i=j;
        }
        System.out.println(ans);
    }
}
