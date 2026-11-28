package Arrays;

public class MergeTwoSortedArray {
    static void main() {
        int[] arr1 = {5,9,10,15,20};
        int[] arr2 = {1,2,6,8,12};
        int size1 = arr1.length;
        int size2 = arr2.length;

        int[] ans  = new int[size1+size2];
        int i = 0;
        int j = 0;

        for (int k = 0; k < size1+size2; k++) {
            if(arr1[i]>arr2[j]){
                ans[k]=arr2[j];
                j++;
            } else  {
                ans[k]=arr1[i];
                i++;
            }
            if(j==size2){
                ans[k] = arr2[j-1];
                k++;
                while (size1+size2!=k){
                    ans[k] = arr1[i];
                    i++;
                    k++;
                }
                break;
            } else if (i==size1) {
                ans[k] = arr2[i-1];
                k++;
                while (size1+size2!=k){
                    ans[k] = arr1[j];
                    j++;
                    k++;
                }
                break;

            }
        }

        for (int k = 0; k <size1+size2 ; k++) {
            System.out.print(ans[k]+" ");
        }


    }
}
