
import java.util.*;
public class pattern{
    public static void main(String args[]){
        int a= 4;
        int b= 6;
        
        for(int i=a; i>=0; i--){
            for (int j=b-i; j>0; j--){
                System.out.print("* ");
            }
            System.out.println(" ");
        }
    }
}