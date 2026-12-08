package LeetCode;

import java.util.ArrayList;

public class LargestNum179 {
    static void main() {
        int[] arr ={3,10,30,32,34,5,90};
        String ans ="";
        ArrayList<Integer> temp  =new ArrayList<>();

        for (int i = arr.length-1; i >0 ; i--) {
           int t1 = arr[i];
           int t2 = arr[i-1];

           if(t1<=9 && t2<=9 ){
               ans += t1;
                ans+=t2;
                i--;
           }

           else if(t1<=9 && t2>9){
               int check = t2%10;
               if(t1>check) {
                   ans+=t1;
               }
               else{
                   ans+=t2;
               }
           }
           else if(t1>9 && t2<=9){
               int check = t1%10;
              if(check<t2) { ans+=t2;
              }
              else{ans+=t1;}

           }
           else if (t1>9 && t2>9) {

               int c1 = t1%10;
               int c2 = t2%10;
//
//               while(c1==c2 ){
//                   t1 /=10;
//                   t2 /=10;
//                   if(t1>9 && t2>9) {
//                       c1 =t1%10;
//                       c2 =t2%10;
//                   }
//               }
//
//             if(c1>c2) ans+=arr[i];
//
//             else ans+=arr[i-1];

               if(c1==0 && c2==0){
                   temp.add(c1);
                   temp.add(c2);
                   i--;i--;
               }
               if(c1==0 && c2!=0){ temp.add(t1); i--;
               ans+=t2; i--;
               }
               if(c2==0 && c1!=0){ temp.add(t2); ans+=t1; i--;i--; }
           }

        }

        for (int i = 0; i <temp.size() ; i++) {
            ans+=temp.get(i);
        }
        System.out.println(ans);
    }
}

// 9