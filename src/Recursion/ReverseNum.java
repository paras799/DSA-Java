package Recursion;
// 2465  246  24 2
// 5 * 1000 +0 = 5000  600+5000 40+5600 5640 5642

public class ReverseNum {
    static void main() {
        int n= 2465;
        System.out.println(revNum(n,0));
    }

    public  static int revNum(int n,int r){
        if(n==0)  return r;
        r = n%10+r*10;
        return revNum(n/10,r);
    }
}
