package Arrays;

public class Seprate0and1By2pointer {
    static void main() {
        int[] arr ={0,1,0,1,1,0,1,0,1,0,0,1};
        int i = 0;
        int j = arr.length-1;

        while(i<j){
            if(arr[i]==1 && arr[j]==0){
                int temp = arr[i];
                arr[i] =arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
            while(arr[i]!=1) i++;
            while(arr[j]!=0) j--;
        }
        for (int k = 0; k < arr.length; k++) {
            System.out.print(arr[k] +" ");
        }
    }
}
