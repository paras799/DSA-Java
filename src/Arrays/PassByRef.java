package Arrays;

public class PassByRef {
    public static void change(int[] x){
        x[2]=x[1]+x[0];
    }
    static void main() {
        int[] arr = {1,50,48,5};

        for (int i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+ " ");
        }
        change(arr);
        System.out.println();
        for (int i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+ " ");
        }
    }
}
