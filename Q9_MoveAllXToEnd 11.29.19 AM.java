import java.util.*;
public class Q9_MoveAllXToEnd {
    public static void moveAllIndex(String str,int index,int count,String newString){
        if(index==str.length()){
            for (int i=0;i<count;i++){
                newString+='x';
            }
            System.out.println(newString);
            return;
        }
        char currentChar=str.charAt(index);
        if(currentChar=='x'){
            count++;
            moveAllIndex(str, index+1, count, newString);
        }else{
            newString+=currentChar;// adding the charactor in the new string 
            moveAllIndex(str, index+1, count, newString);
        }

    }
    public static void main(String args[]){
        String str="xhkkstcxlrixnj";
        moveAllIndex(str, 0, 0, "");
    }
}
