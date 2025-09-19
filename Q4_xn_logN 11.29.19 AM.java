import java.util.*;
public class Q4_xn_logN {
    public static int calculate(int a, int n){
        if(a==0){
            return 0;
        }
        if(n==0){
            return 1;
        }
        if(n%2==0){
            return calculate(a, n/2)*calculate(a, n/2);
        }
        else{
            return calculate(a, n/2)*calculate(a, n/2)*a;
        }
    }
    public static void main(String args[]){
        int a= 2;
        int n= 5;
        int ans=calculate(a, n);
        System.out.println(ans);
    }
}
