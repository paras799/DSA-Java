package Arrays;

import java.util.Vector;

public class AddTwoNumber {
    static void main(String[] args) {
        int[] arr1 = {1,5,4,9,8,5,8,9,9,0};
        int[] arr2 = {5,8,7,5,8,9,6,3};
        int carry=0;
        int size1 = arr1.length-1;
        int size2 = arr2.length-1;
        Vector<Integer> ans = new Vector<>();

        for (int i = 0; i < arr2.length; i++) {

            if(arr1[size1]+arr2[size2]+carry>=10) {
                ans.add(0, (arr1[size1] + arr2[size2]+carry) - 10);
                carry = 1;

            }
            else {

                ans.add(0, (arr1[size1] + arr2[size2]+carry) - 10);
                carry=0;
            }
            size1--;
            size2--;
        }
        for (int i = size1; i >= 0; i--) {
            if (carry==1) {ans.add(0,arr1[i]+carry);
                            carry=0;
            }
            else  ans.add(0,arr1[i]);
        }



        System.out.println(ans);
    }
}
