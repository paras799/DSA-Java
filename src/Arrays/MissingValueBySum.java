package Arrays;

public class MissingValueBySum {
    static void main() {
        int[] arr ={1,5,7,4,2,3,8,6};
        long sum=0;
        long size  =arr.length;

        for (int i = 0; i <size; i++) {
            sum+=arr[i];
        }

        long sum2 = ((size+1)*(size+2))/2;
        System.out.println(sum+" "+sum2);
        if(sum==sum2) System.out.print("No Missing value found. ");
        else System.out.print("Missing value is : "+(sum2-sum));
    }
}
