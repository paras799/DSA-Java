package Arrays;

public class ReveseArray {
    static void main() {
        int[] arr = {4,5,8,9,10};
        int i= 0;
        int j =arr.length-1;

        for (int k = 0; k <arr.length/2 ; k++) {
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        for (int k = 0; k <arr.length ; k++) {
            System.out.print(arr[k]+" ");
        }
    }
}
