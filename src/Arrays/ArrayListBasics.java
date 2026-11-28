package Arrays;

import java.util.ArrayList;

public class ArrayListBasics {
    static void main() {

        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(10);
        arr.add(15);
        arr.add(80);
        arr.add(150);
        arr.add(103);
        for (int i = 0; i <10; i++) {
            System.out.println( arr.get(i));

        }
    }
}
