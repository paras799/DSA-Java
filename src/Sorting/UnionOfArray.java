package Sorting;

import java.util.ArrayList;

public class UnionOfArray {
    static void main() {
        int[] arr1 = {1,2,5,9,10,50};
        int[] arr2 = {1,5,7,8,10,100};

        ArrayList<Integer> ans = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i<arr1.length && j< arr2.length){
            if(arr1[i]==arr2[j]){
                ans.add(arr1[i]);
                i++;
                j++;
            }
            else if (arr1[i]<arr2[j]) {
                ans.add(arr1[i]);
                i++;
            }
            else {
                ans.add(arr2[j]);
                j++;
            }
        }
        if(i>=arr1.length){
            while (j<arr2.length){
                ans.add(arr2[j++]);
            }
        } else if (j>=arr2.length) {
            while (i<arr1.length){
                ans.add(arr1[i++]);
            }
        }

        for (int k = 0; k < ans.size(); k++) {
            System.out.print(ans.get(k) +" ");
        }
    }
}
