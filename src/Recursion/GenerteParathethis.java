package Recursion;
// Not Working
import java.util.ArrayList;

public class GenerteParathethis {
    static void main() {
        int n = 3;
        ArrayList<String> ans = new ArrayList<>();


        generate(ans,"",0,0,n);
        System.out.print(ans);
    }

    public static ArrayList<String> generate(ArrayList<String> ans,String str,int rc,int lc,int n){

        if(rc==n&&lc==n) {
            ans.add(str);
            return ans;
        }
        else if(lc==rc){
                str+="(";
                lc++;
                generate(ans, str, rc, lc, n);
                return ans;
            }
        else if(lc==n ) {
            while (rc!=n){
                str+=")";
                rc++;
            }
            ans.add(str);
            return ans;
        }
        else if (rc < lc) {
            generate(ans, str + ")", rc + 1, lc, n);
        }


            else if(rc<n && lc < n) {
                generate(ans, str+"(", rc, 1+lc, n);
                generate(ans, str+")", 1+rc, lc, n);
            }

            return ans;
    }
}
