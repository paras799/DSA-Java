package Arrays;

public class Seprate0And1And2 {
    static void main(String[] args) {
        int[] arr ={0,2,1,0,1,2,0,1,0,2};
        int noz = 0;
        int noo = 0;
        int not = 0;


        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]==0) noz++;
            else if (arr[i]==1) noo++;
            else not++;
        }

        for ( int k =0; k < noz; k++) {
            arr[k] = 0;
        }
        for (int i = noz; i <noo+noz ; i++) {
            arr[i] = 1;
        }
        for (int i = noo+noz; i < arr.length ; i++) {
            arr[i] = 2;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
