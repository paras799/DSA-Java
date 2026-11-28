package Arrays;

import java.util.Arrays;

public class DeepAndShallowCopy {
    static void main(String[] args) {
        int[] arr = {10,5,6,88};
        // shallow copy
        int[] shallow = arr;
        System.out.print(shallow);
        System.out.println(arr);

        int[] deep = Arrays.copyOf(arr,6);
        deep[1]=55;
        System.out.println(arr[1]);
        System.out.println(deep[1]);
    }
}
