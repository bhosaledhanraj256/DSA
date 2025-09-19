import java.util.*;
public class PrintingN{
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);

    int x=5;
    int n=x;
    for(int i=0; i<x; i++){
        for(int j=0;j<x;j++){
         if(j==0){
            System.out.print(" * ");
         }else
         if(i==j){
            System.out.print(" * ");
         }else
        if(j==n-1){
                System.out.print(" * ");
         }
         else{
            System.out.print("   ");
         }
         

        }
        System.out.println();

    }
    }
}