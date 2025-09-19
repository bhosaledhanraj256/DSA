import java.util.*;
public class StarDiamond1{
    public static void main(String args[]){
        // for spaces
        int a=4;
        // printing the lines
        for(int i=1; i<=a; i++){
            // printing the spaces
            for(int j=1; j<=a-i;j++){
                System.out.print(" ");

            }
            // for printing stars
            
            for(int j=1;j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        // for second half
       for(int i=a; i>=1; i--){
            // printing the spaces
            for(int j=1; j<=a-i;j++){
                System.out.print(" ");

            }
            // for printing stars
            
            for(int j=1;j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
}
}
