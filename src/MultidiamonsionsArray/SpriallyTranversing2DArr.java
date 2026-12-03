package MultidiamonsionsArray;

public class SpriallyTranversing2DArr {
    static void main() {
        int[][] arr ={ {5,6,8,2},
                       {10,15,11,18},
                       {10,18,12,21},
                       {1,15,4,5}};
        int fcol = 0;
        int lcol = arr[0].length-1;
        int frow = 0;
        int lrow = arr.length-1;
        System.out.println(fcol + " "+ frow +" "+lcol+" "+lrow);

        while (frow<=lrow && fcol<=lcol) {
            for (int i = fcol; i <= lcol; i++) {
                System.out.print(arr[frow][i] + " ");
            }
            frow++; // frow=1
            for (int i = frow; i <= lrow; i++) {
                System.out.print(arr[i][lcol] +" ");
            }
            lcol--; // lcol = 3
            for (int i = lcol; i >= fcol; i--) {
                System.out.print(arr[lrow][i] + " ");
            }
            lrow--;
            for (int i = lrow; i >= frow; i--) {
                System.out.print(arr[i][fcol]+ " ");
            }
            fcol++;
        }
    }
}
