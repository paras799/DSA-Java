package Recursion;

public class SearchInArr {
    static void main() {
        int[] arr ={5,6,1,2,8,9,10,10,10,15,15,88};
        System.out.println(exties(arr,10,0,arr.length-1));
    }

    public static int exties(int[] arr, int target,int low,int high){
        if(low>high) return -1;
        int mid = low+ (high-low/2);
        if(arr[mid]==target) {
            if(arr[mid-1]==arr[mid]) return exties(arr, target, low, mid-1);
            else return mid;
        } else if (arr[mid]>target) return exties(arr, target, low, mid-1);
        else return exties(arr, target, mid+1, high);
    }

//    public static boolean exties(int[] arr, int ele,int idx){
//        if(idx==arr.length) return false;
//        if(arr[idx]==ele) return true;
//        return exties(arr, ele,idx+1);
//    }
}
