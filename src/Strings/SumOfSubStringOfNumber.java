package Strings;

public class SumOfSubStringOfNumber {
    static void main() {
        String s ="4895102";
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                sum += (Integer.parseInt(s.substring(i,j+1)));
                System.out.print(s.substring(i,j+1)+ " ");
            }
            System.out.println();
        }

        System.out.println("Sum is : "+ sum);
    }
}
