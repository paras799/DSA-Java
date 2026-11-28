package Arrays;

public class WaveArray {
    static void main() {
        int[] arr = {1,2,3,4,5};

        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i]<arr[i+1]) {
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
                i++;
            }
        }




        for (int i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
