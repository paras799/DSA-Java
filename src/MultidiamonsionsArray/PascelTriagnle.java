package MultidiamonsionsArray;

import java.util.ArrayList;
import java.util.Scanner;

public class PascelTriagnle {

    public  static ArrayList<ArrayList<Integer>> Pascel(int n){
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            arr.add(new ArrayList<>());
            for (int j = 0; j <= i; j++) {
                if(i==j || j==0){
                    arr.get(i).add(1);
                }
                else {
                    int temp1 = arr.get(i-1).get(j-1);
                    int temp2 = arr.get(i-1).get(j);
                    arr.get(i).add(temp1+temp2);
                    //1
                    //1 1
                    //1 2 1
                    //1 3 3 1
                }
            }
        }
            return arr;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer> > arr = Pascel(n);

        System.out.println(arr);
        for (ArrayList<Integer> intList : arr){
            for (int num :intList ){
                System.out.print(num+" ");
            }
            System.out.println();
        }
    }
}
