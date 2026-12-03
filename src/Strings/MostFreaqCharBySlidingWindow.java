package Strings;

import java.util.Arrays;

public class MostFreaqCharBySlidingWindow {
    public  static char getMostFeaqChar(String s){
        char[] arr = s.toCharArray();

        int maxFeauq = 0;
        char ans = arr[0];
        int j = 0;

        Arrays.sort(arr);

        for (int i = 0; j <arr.length ; i++) {
            j=i;
            while (j<arr.length && arr[i]==arr[j])   j++;
            int count = j-i;
            if(maxFeauq<count){
                maxFeauq = count;
                ans = arr[i];
            }
        }
        return ans;
    }
    static void main() {
        String s = "stringnzzz";

        System.out.println(getMostFeaqChar(s));
    }
}
