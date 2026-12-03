package BinarySearch;

public class FindSingleAmongDouble {

    static void main(String[] args) {
        int[] arr = {1,1,2,2};
        int  i = 0;
        int j = arr.length-1;
        int mid =-1;
        int idx = -1;
        System.out.println(arr.length);

        if(arr.length%2==0) idx=-1;
        else if(arr[0]!=arr[1]) idx = 0;
        else if (arr[j]!=arr[j-1]) idx=j;
        else{
        while (i<=j){



            mid = i+(j-i)/2;

            if(arr[mid]!=arr[mid-1] && arr[mid]!=arr[mid+1]){
                idx = mid;
                break;
            } else if (arr[mid]!=arr[mid+1]) {
                int count  = mid-i+1;
                if(count%2==0){
                    i = mid+1;
                }
            }
            else {
                int count = j-mid+1;
                if(count%2==0) j=mid-1;
            }
        }
}
        System.out.println("Single Element found at : "+(idx==-1?null:idx) +" index.");
        System.out.println("And element is : "+ (idx==-1?null:arr[idx]));
    }
}


