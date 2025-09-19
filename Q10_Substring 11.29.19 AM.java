import java.util.*;

public class Q10_Substring{
    public static void recursionclass(String str,int inx, String newString){
        if(inx==str.length()){
            System.out.println(newString);
            return;
        }
        char currentChar= str.charAt(inx);

        // for getting 

        recursionclass(str, inx+1, newString+currentChar);
        // for losing
        recursionclass(str, inx+1, newString);
    }
    public static void main(String args[]){

        String str= "abc";
        recursionclass(str, 0, "");
    }
}