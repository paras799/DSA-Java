package Sorting;

import java.util.ArrayList;

public class FIndDuplicateArrNum {
    static void main() {
        int[] arr ={8,7,8,4,1,8,3,7};
        ArrayList<Integer> ans = new ArrayList<>();

        int i = 0;

        while (i<arr.length){
            int ele = arr[i];
            int cidx = ele-1;

            if(i+1==ele) i++;
            else {
                if(ele==arr[cidx]){
                    ans.add(ele); i++;}
                else{
                int temp = ele;
                arr[i] = arr[cidx];
                arr[cidx] = temp;}
            }
        }
        i=1;

        for (int ele : arr){
            if(ele==i) i++;
            else{ System.out.println("Duplicate element is : "+arr[i-1]); break;}
        }
        System.out.println(ans);
    }
}
