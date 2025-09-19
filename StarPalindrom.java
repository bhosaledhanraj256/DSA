import java.util.*;

public class StarPalindrom {
    public static void main (String args[]){
        int a = 6;
        // outer loop

        for(int i=1; i<=a; i++){
            // inner loop 
            // spaces

            for(int j=1; j<=a-i; j++){
                System.out.print(" ");
            }
            // for number printing
            for(int j=i; j>=1;j--){
                System.out.print(j);

            }
            // reverce number printing
            for(int j=2; j<=i;j++){
                System.out.print(j);
            }
            System.out.println(" ");
        }
    }
}
