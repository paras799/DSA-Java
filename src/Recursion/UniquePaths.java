package Recursion;

public class UniquePaths {
    static void main() {

        System.out.println(UniquePathCount(3,3));
    }

    public static int UniquePathCount(int m,int n){
        if(m==1 || n==1) return 1;
        return UniquePathCount(m-1,n)+UniquePathCount(m,n-1);
    }
}
