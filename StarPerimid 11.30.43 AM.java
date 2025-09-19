import java.util.*;

public class StarPerimid {
    public static void main(String args[]){
        int a = 8;
        for(int i=1; i<=a; i++){
            // for space
            int space= (a/2);
            for (int j = 1; j<=a-i; j++){
                System.out.print(" ");
            }
            for (int j = 1; j<=i; j++){
                System.out.print(i+(" "));
            }
            System.out.println("  ");

        }
    }

}
