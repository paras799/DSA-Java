package Strings;

public class MostFraqCharByFrqArr {
    public  static  char getMaxFeaqChar(String s){
       int[] freqArr = new int[26];
        int maxFreq = 0;
        char ans = s.charAt(0);

        for (int i = 0; i < s.length(); i++) {
            freqArr[s.charAt(i)-97]++;
        }

        for (int i = 0; i < freqArr.length; i++) {
            if(freqArr[i]>maxFreq) {
                maxFreq = freqArr[i];
                ans = (char)(i+97);
            }
        }

        return ans;
    }
    static void main() {
        String s = "parasss";

        System.out.println("ans is : "+getMaxFeaqChar(s));
    }
}
