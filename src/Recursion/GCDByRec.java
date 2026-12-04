package Recursion;

import com.sun.management.GcInfo;

public class GCDByRec {
    static void main() {
        int n1= 81;
        int n2 = 27;

        System.out.print((n1>n2)?GCD(n2,n1):GCD(n1,n2));
    }
    public static int GCD(int rem,int n2){
        if(rem==0) return n2;
        int tempRem = n2%rem;
        return GCD(tempRem,rem);
    }
}
