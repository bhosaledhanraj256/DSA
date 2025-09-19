import java.util.*;
public class Q3_Fibona{
    public static void fibona(int a , int b ,int n){
        if (n ==0){
            return;
        }
        int c=a+b;
        System.out.println(c);
        fibona(b, c, n-1);

    }
    public static void main(String args[]){
        int a=0;
        int b=1;
        int n = 7;
        System.out.println(a);
      
        System.out.println(b);
        fibona(a, b, n-2);

    }
}