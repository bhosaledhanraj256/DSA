import java.util.*;
public class honie{
    public static void printHoine(int n, String src,String helper, String dest){
        if(n==1){
            System.out.println("disk transfered "+n+" from "+src+" to "+dest);
            return;

        }
        printHoine(n-1, src, dest, helper);
        System.out.println("disk "+n+ " is transfered "+src+" to "+dest);
        printHoine(n-1, helper,src ,dest );
    }
    public static void main(String args[]){
        int n=3;// Number of disks is 3
        printHoine(n, "S", "H", "D");
    }
}
