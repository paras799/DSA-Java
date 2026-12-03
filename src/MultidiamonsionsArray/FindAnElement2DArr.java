package MultidiamonsionsArray;

import java.util.Scanner;

public class FindAnElement2DArr {
    static void main() {
        int[][] arr ={{5,6,8,2},{10,15,11,18},{10,18,12,21}};
        int i = 0;
        int j = arr[0].length-1;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        boolean isFound = false;
     
        
        while (i<arr.length && j>=0){
            if(arr[i][j]==n){
                isFound=true;
                break;
            } else if (arr[i][j]<n) {
                i++;
            }
            else {
                j--;
            }
        }
        if(isFound) System.out.println("Element found at : "+i+"th row and "+j+"th column.");
        else System.out.println("Element not found.");
    }
}
