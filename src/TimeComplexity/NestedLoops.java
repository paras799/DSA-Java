package TimeComplexity;

public class NestedLoops {
    static void main() {
        int n = 10;
        int count=0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <=i ; j++) {
                count++;
            }
        }
        System.out.println(count);
    }
}
// 1 2 3 4 5 6 + n
// 45+10 = 55