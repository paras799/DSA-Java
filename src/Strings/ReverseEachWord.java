package Strings;

public class ReverseEachWord {
    static void main() {
        String s = "Never stop ,Never Cry";
        int i =0;
        int j =0;
        String ans = "";

        while (j<s.length()){

            while(j<s.length() && s.charAt(j)!=' ' ) j++;

            String temp = s.substring(i,j);

            StringBuilder sb1 = new StringBuilder(temp);
            ans = ans+ sb1.reverse()+" ";

            while (j<s.length() && s.charAt(j)==' ') j++;
            i=j;
        }

        System.out.println(ans);

    }
}
