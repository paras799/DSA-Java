package Recursion;

import java.util.ArrayList;

public class PowerSetOfString {
    static void main() {
        String s ="abc";
        ArrayList<String> ans = new ArrayList<>();
            powerSetOfStr(s,"",ans,0);
            for (String str:ans){
                System.out.print(str+" ");
            }
    }

    public static ArrayList<String> powerSetOfStr(String s,String ansTemp,ArrayList<String> ans,int idx){
        // pqrt "" {} 0
        // p

        // pqrt p ans 1
        // q
        // pqrt pq ans 2
        // pqrt p ans 2


        // pqrt pq ans 2
        // r
        // pqrt pqr ans 3
        // t
        // pqrt pqrt ans 4

        // pqrt pq ans 3

        // pqrt "" ans 1

        // pqrt pq ans 2
        // pqrt p ans 2

        // pqrt q ans 2

        // pqrt
        if(idx==s.length()){
            ans.add(ansTemp);
            return ans;
        }
        char ch = s.charAt(idx);
        powerSetOfStr(s, ansTemp+ch,ans,idx+1);
        powerSetOfStr(s, ansTemp, ans, idx+1);
        return ans;
    }
}
