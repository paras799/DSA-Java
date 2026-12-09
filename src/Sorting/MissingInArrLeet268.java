package Sorting;

public class MissingInArrLeet268 {
    static void main() {
        int[] arr ={0,3,1,4,2};

        int i =0;
        while (i<arr.length){
            if(i==arr[i]) i++;
            else if(arr[i]>=arr.length) i++;
            else {
                int cidx = arr[i];
                int temp = arr[i];
                arr[i] = arr[cidx];
                arr[cidx] = temp;
            }
        }
        for (int ele : arr){
            System.out.print(ele +" ");
        }
        int j = 0;
        for ( j = 0; j < arr.length; ) {
            if(j==arr[j] ) j+=1;

            else {
                System.out.println("Missing element is : "+j); break;
            }
        }

        if(arr.length == j)   System.out.print("Missing element is : "+j);
    }
}
