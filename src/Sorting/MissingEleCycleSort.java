package Sorting;

public class MissingEleCycleSort {
    static void main() {
        int[] arr ={6,5,4,7,2,1,3};

// 8,1,4,7,2,1,3
        // 1 2 3 4 5 6 7
        for (int j = 0; j < arr.length; ) {
            int ele = arr[j];
            int cidx = ele-1;

            if(cidx>=arr.length) j++;
            else if (j+1 == ele) j++;
            else {
              int temp = arr[j];
              arr[j] =  arr[cidx];
              arr[cidx] = temp;
            }

        }
// 1 2 3 4 5 6 7

        int i = 1;
        for (int ele:arr){
           if(i==ele) i++;
           else{ System.out.println("Missing element is : "+i); break;}
        }
        if(i==arr.length+1) System.out.print("Missing element is : "+(arr.length+1));
    }
}
