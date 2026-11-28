package Arrays;

import java.util.ArrayList;

public class ArrayListReverse {
    static void main() {
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(50);
        arr.add(8);
        arr.add(58);
        arr.add(90);
        arr.add(1,100);

        System.out.println(arr);

        int i = 0;
        int j = arr.size()-1;

        while (i<j){
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;
        }
        System.out.println(arr);

    }
}
