package Recursion;

public class KthStairProblem {
    static void main() {
        int n = 3;

        System.out.println(KthStair(n));

    }
    public static int KthStair(int n){
        if(n==1) return 1;
        else if(n==2) return 2;
        return KthStair(n-1)+KthStair(n-2);
    }
}
