package Recursion;

import java.util.ArrayList;

public class SubSetSum {
    static void main() {
        int[] arr = {1,2,1};
        ArrayList<Integer> ans =new ArrayList<>();
              ans= subSet(arr,0,ans,0);
              int sum = 0;
              for (int ele: ans){
                  sum+=ele;
                  System.out.print(ele+" ");
              }
        System.out.println();
        System.out.print(sum);
    }

    public static ArrayList<Integer> subSet(int[] arr, int sum, ArrayList<Integer> ans, int idx){

        if(idx==arr.length){
            ans.add(sum);
            return ans;
        }

        int temp = arr[idx];
        subSet(arr, sum, ans, idx+1);
        subSet(arr, sum+temp, ans, idx+1);
        return ans;
    }
}
