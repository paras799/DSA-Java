package Recursion;

public class GCD {
    static void main() {
        int n1 = 81;
        int n2 = 30;
        int max= 1;
        int min = n1<n2?n1:n2;
        for (int i = 1; i <= min ; i++) {
            if(n1%i==0 && n2%i==0) max =i;
        }

        System.out.println(max);
    }
}
