import java.util.*;

public class StarRight_incal {
    public static void main(String args[]){
        int a = 6;
        for(int i =1; i<=a; i++){
            // for spaces
            for(int j=1; j<=a-i; j++){
                System.out.print("  ");
            }
            // for stars
            for(int j=1; j<=a; j++){
                System.out.print("* ");
            }
            System.out.println(" ");
        }
    }
}