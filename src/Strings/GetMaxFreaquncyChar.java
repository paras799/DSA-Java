package Strings;

public class GetMaxFreaquncyChar {

    public  static  char getMaxFeaqChar(String s){
       int size = s.length();
       int maxFeaq = 0;
       char ans = s.charAt(0);

        for (int i = 0; i < size; i++) {
                int count = 1;
                char ch = s.charAt(i);
            for (int j = i+1; j <size ; j++) {

                if(s.charAt(j)==ch) count++;

            }

            if(count>maxFeaq){
                maxFeaq = count;
                ans = ch;
            } else if (count==maxFeaq && ans>ch) {
                ans = ch;
            }

        }
        return ans;
    }
    static void main() {
        String s = "annagramnmmozzzz";

        System.out.println("ans is : "+getMaxFeaqChar(s));
    }
}
