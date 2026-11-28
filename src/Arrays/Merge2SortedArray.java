package Arrays;

public class Merge2SortedArray {
    static void main() {
        int[] arr1 = {2,6,8,10,66,100};
        int[] arr2 = {5,7,10,12,50,150,222};
        int size1 = arr1.length;
        int size2 = arr2.length;
        int[] ans = new int[size1+size2];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i!=size1 && j!=size2 && k<size1+size2){
            if (arr1[i]>=arr2[j]){
                ans[k] = arr2[j];
                j++;
                k++;
            }
            else {
                ans[k] = arr1[i];
                i++;
                k++;
            }
        }
        if(i==size1){
            while (j!=size2){
                ans[k]=arr2[j];
                k++;j++;
            }
        }
       else if(j==size2){
            while (i!=size1){
                ans[k]=arr1[i];
                k++;i++;
            }
        }
        for (int l = 0; l < size1+size2; l++) {
            System.out.print(ans[l]+" ");
        }


    }
}
