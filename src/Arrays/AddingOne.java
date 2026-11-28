package Arrays;

import java.util.Vector;

public class AddingOne {
    static void main() {
        Vector<Integer> arr = new Vector<>();
        arr.add(5);
        arr.add(0);
        arr.add(9);
        arr.add(9);
        int size = arr.size()-1;

        if(arr.get(size)!=9) arr.set(size,arr.get(size)+1);
        else{
            int temp =size;
            while(arr.get(temp) == 9){
                arr.set(temp,0);
                temp--;
            }
            arr.set(temp,arr.get(temp)+1);
        }

        System.out.println(arr);
    }
}
