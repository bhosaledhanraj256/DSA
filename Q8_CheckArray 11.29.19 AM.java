import java.util.*;
public class Q8_CheckArray {
    

    public static boolean CheckArr(int Arr[],int index){
        if(index==Arr.length-1){
            return true;
        }
       
        if(Arr[index]<Arr[index+1]){
            return CheckArr(Arr, index+1);
        }else{
            return false;
        }
    }
   
    public static void main(String args[]){
        int Arr[]={1,3,10,7,9};
        System.out.println( CheckArr(Arr, 0));
    }
}
