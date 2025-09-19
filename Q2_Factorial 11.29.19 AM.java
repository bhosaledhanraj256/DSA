import java.util.*;

public class Q2_Factorial {
    public static int factorial(int n){
        if(n==1||n==0){
            return 1;
        }
        int multiplication = factorial(n-1);
        int fact_is = multiplication * n;
        return fact_is;
    }
    public static void main(String args[]){
        int n=5;
        int ans = factorial(n);
        System.out.println(ans);
    }
}

