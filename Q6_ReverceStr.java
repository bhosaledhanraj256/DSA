import java.util.*;

public class Q6_ReverceStr {
    public static void ReverceFun(String src, int inx){
        if(inx == 0){
            System.out.println(src.charAt(inx));
            return;

        }
        System.out.print(src.charAt(inx));
        ReverceFun(src, inx-1);
       
    }
    public static void main(String args[]){
        String src = "abcd";
        ReverceFun(src, src.length()-1);

    }
}
