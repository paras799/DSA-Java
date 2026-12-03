package MultidiamonsionsArray;

import java.util.ArrayList;
import java.util.Scanner;

public class PascelTri2 {



    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter row number : ");
        int n = sc.nextInt();

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i <n+1 ; i++) {
            ans.add(new ArrayList<>());
            for (int j = 0; j <= i; j++) {
                if(j==0 || i==j){
                    ans.get(i).add(1);
                }
                else {
                    int temp = ans.get(i-1).get(j) + ans.get(i-1).get(j-1);
                    ans.get(i).add(temp);
                }
            }
        }

        System.out.println("Ans is : "+ ans.get(n));
    }
}
