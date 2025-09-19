import java.util.*;
public class Q7_Accorances{
    public static int first =-1;
    public static int last=-1;

    public static void accor(String src, int index,int element){
        if(index==src.length()){
            System.out.println(first);
            System.out.println(last);
            return;
        }
        int currentChar=src.charAt(index);
        if(currentChar==element){
           if( first==-1){
            first=index;
        }else{
            last=index;
        }}
        accor(src, index+1, element);
    }
    public static void main(String args[]){
        String src="abbjfjjavvjnjdaaak";
        accor(src, 0,'a');
    }
}