import java.util.*;
public class Q5_Henoi{
    public static void TransFormation(int n, String src, String helper, String dest){
        if(n==1){
            System.out.println("disk  transformed "+n+" from "+src+" to "+dest);
            return;
        }
        TransFormation(n-1, src, dest, helper);
        System.out.println("disk  transformed "+n+" from "+src+" to "+dest);
        TransFormation(n-1, helper,src,  dest);
    }
    public static void main(String args[]){
        int n=3;
        TransFormation(3, "S","H", "D");
    }
}