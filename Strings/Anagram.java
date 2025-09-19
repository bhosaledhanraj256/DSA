import java.util.Arrays;

public class Anagram {
    public static boolean yesNo(String str,String str2){
        if(str.length()!=str2.length()){
            return false;
        }
       String str3= str.toLowerCase();
       String str4= str2.toLowerCase();
       char[] arr1=str3.toCharArray();
        char[] arr2=str4.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        
       return Arrays.equals(arr1, arr2);
    }
    public static void main(String args[]){
        String str=( "DhanrajBhosale");
        String str2=("BhosaleDhanraj");
        
        boolean ans=yesNo(str, str2);
        System.out.println("");
        if(ans==true){
            System.out.println("these two string are in anagram.");
        }else{
            System.out.println("Strings are not in anagram");
        }
    }
}
