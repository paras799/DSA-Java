package Arrays;

public class Seprate0And1 {
    static void main() {
        int[] arr ={0,1,0,1,1,0,0,0,1,0};
        int size = arr.length;

        for (int i = 0; i < size-1; i++) {
            if(arr[i]==1){
                int j = i+1;
                while(arr[j]==1){
                    if(j==size-1) break;
                    j++;
                }
                int temp = arr[i];
                arr[i]= arr[j];
                arr[j]=temp;
            }
        }

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
