import java.util.*;

public class patternPrinting {
    public static void main(String args[]){
        int n=6;
        for(int i=1; i<n;i++){
            for(int j=n-i;j>0;j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
