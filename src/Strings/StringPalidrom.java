package Strings;

public class StringPalidrom {
    static void main() {
        String s = "malayalam";
        boolean isPalidrom = true;

        for (int i = 0; i < s.length()/2; i++) {
            if(s.charAt(i)!=s.charAt(s.length()-i-1)) {isPalidrom=false;
            break;}
        }

        if(isPalidrom) System.out.println("Strring is Palidrom.");
        else System.out.println("string is not palidrom.");
    }
}
