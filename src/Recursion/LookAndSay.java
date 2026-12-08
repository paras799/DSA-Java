package Recursion;

public class LookAndSay {
    static void main() {
      int n = 5;
        System.out.print(lookAndSay(n));

    }

    public static String lookAndSay(int n){
        if(n==1) return "1";
        String str = lookAndSay(n-1);

        int i = 0;
        String ans="";
        int count = 1;
        while (i<=str.length()-1){
            if(i==str.length()-1) {ans+= ""+count +str.charAt(i); i++;}
            else if (str.charAt(i)==str.charAt(i+1)) {
                count++;
                i++;
            }
            else{
                ans+=""+count+str.charAt(i);
                count=1;
                i++;
            }
        }

        return ans;
    }
}
// ans = 11 12 21
// 1 2 1 1
//       i
