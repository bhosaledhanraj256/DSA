import java.util.*;

public class Q4_xn {
    public static int calculate(int x, int n){
            if(x==0){
                return 0;
            }
            if(n==0)
       {
        return 1;
       }
       int xPownm1=(calculate(x, n-1));
       int xpow=x*xPownm1;
        return xpow;
    }
    public static void main(String arrgs[]){
        int x=2; 
        int n=5;
        
        System.out.println(x);
        
        int ans=calculate(x, n);
        System.out.println(ans);

    }
}
