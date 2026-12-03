package Strings;

import java.util.Arrays;

public class MostFraquentChar {

    public static char mostFrequantChar(String s){
        int max = 0;
        char[] arr = s.toCharArray();

        int idx = -1;
        Arrays.sort(arr);

        for (int i = 1; i < arr.length;) {
           int count = 1;

           while ( i+1< arr.length && arr[i]==arr[i+1] ){ count++;
           i++;
           }
           if(count>max) {
               max = count;
               idx=i;
           }
           i++;
        }

        return arr[idx];
    }

    static void main() {
        String s = "chraaaarrayyyy";
        // aaachrrry
        // c =1
        System.out.println(mostFrequantChar(s));
    }
}
