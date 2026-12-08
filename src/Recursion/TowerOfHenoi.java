package Recursion;

public class TowerOfHenoi {
    static void main() {
        int n = 3;

        henoi(n,'A','B','C');
    }
    public static void henoi(int n,char src,char helper,char des){
        if(n==0) return;
        // n-1 disk put in helper via des
        henoi(n-1,src,des,helper);

        // put n to des
        System.out.println("Put "+n+" "+src+" to "+des);

        // put n-1 disks put helper to des via src
        henoi(n-1,helper,src,des);
    }
}
