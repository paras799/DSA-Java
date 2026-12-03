package Strings;

public class ChangeTheString {
    static void main() {
        String s = "abCD";

        if(s.charAt(0)>=65 && s.charAt(0)<=91){
            s = s.toUpperCase();
        }
        else s=s.toLowerCase();

        System.out.println(s);
    }
}
