package Arrays;

import java.util.Arrays;

public class MissingInArr {
    static void main() {
        int[] arr ={1,3,2,4,6,9,8};
        boolean flag = true;
        Arrays.sort(arr);

        for(int i=0;i<arr.length-1;i++){
            if(arr[i]+arr[i+1]==i+1+i+1+1){

            }
            else{
                flag=false;
                System.out.print("Missing value is : "+ (arr[i]+1));
                break;
            }
        }
        if(flag) System.out.print("No Missing value found. ");
    }
}
