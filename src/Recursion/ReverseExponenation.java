package Recursion;

public class ReverseExponenation {
    public  static int revExp(int n){
        if(n==10)  n=1;
        return pow(n,n);
        // pow(3,3)
    }
    public static int pow(int b,int e){
        if(e==1) return b;
        int call =pow(b,e/2);
        return (e%2==0)? (call*call): (call*call*b);
        // pow(3,1)*pow(3,1)
    }
    static void main() {
        int n = 5;

        System.out.println(revExp(9));
    }
}
