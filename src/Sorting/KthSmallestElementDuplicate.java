package Sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class KthSmallestElementDuplicate {
    static void main() {
        int[] arr = {8,6,99,1,5,8,8,1,5,23,45,10 };

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter k :");
        int k = sc.nextInt();

        Arrays.sort(arr);

        // 1 1 5 5 6 8 8 8 10 23 45 99
        ArrayList<Integer> ans = new ArrayList<>();

        int i = 0;
        int j = i+1;

        while (i<arr.length && j<arr.length+1){
            if(i==arr.length-1) {
                ans.add(arr[i]);
                break;
            }
            if(arr[i]==arr[j]){
                i++;
                j++;
            }
            else {
                ans.add(arr[i]);
                i++;j++;
            }

        }
        for (int l = 0; l < ans.size(); l++) {
            System.out.print(ans.get(l)+" ");
        }
        System.out.println();
        System.out.print(k+"th Smallest element is : "+ ans.get(k-1));
    }
}
