package Recursion;

import java.util.ArrayList;

public class GenerateParathesthis {
    static void main() {
        int n = 3;
        ArrayList<String> ans = new ArrayList<>();
        ans  = generate(0,0,n,"",ans);
        System.out.print(ans);
    }

    public static ArrayList<String> generate(int lc,int rc,int n,String str,ArrayList<String> ans){
        if(lc==n && rc == n ){
            ans.add(str);
            return ans;
        }
        if(lc<n) {
            generate(lc+1,rc,n,str+"(",ans);
        }
        if(rc<lc) generate(lc, rc+1, n, str+")", ans);
        return ans;
    }
}
