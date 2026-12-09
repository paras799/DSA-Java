package Sorting;

public class FindDuplicateCycleSort {
    static void main(String[] args) {
        int[] arr ={8,7,8,4,1,8,3,7};
        //0 1 2 3 4 5 6
        //1 2 3 4 5 6 5          1

        // ele = 5   temp = 5
        // cidx = 4
        int i = 0;

        while (i<arr.length){
            int ele = arr[i];
            int cidx = ele-1;

            if(i+1==ele) i++;
            else {
                if(ele==arr[cidx]){
                  break;}
                int temp = ele;
                arr[i] = arr[cidx];
                arr[cidx] = temp;
            }
        }
        i=1;

        for (int ele : arr){
            if(ele==i) i++;
            else{ System.out.println("Duplicate element is : "+arr[i-1]); break;}
        }

    }
}
