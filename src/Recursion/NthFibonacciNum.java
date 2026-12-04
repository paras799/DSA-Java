package Recursion;

public class NthFibonacciNum {
    static void main() {
        int n = 5;

        System.out.println(NthFibo(1));
    }
    public static int NthFibo(int n){
        if(n==0 || n==1) return n;
        return NthFibo(n-1)+NthFibo(n-2);
    }
}
