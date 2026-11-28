package Arrays;

import java.util.Arrays;

public class SecondMaxElement {
    static void main() {
        int[] arr = {4,55,99,6,3,100,100,101};
//        Arrays.sort(arr);
//        System.out.print("Second Largest element is : "+ arr[arr.length-2]);
        int largest=arr[1];
        int sl=0;

        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]>largest) {
                sl = largest;
                largest=arr[i];
            }
        }
        System.out.print("2nd largest ele : "+ sl);
    }
}
