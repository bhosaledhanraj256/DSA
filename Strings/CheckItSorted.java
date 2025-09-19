import java.util.*;

public class CheckItSorted {
    static void checkArray(int arr[],int i){
        if(i==arr.length-1){
            System.out.println("Array is sorted.");
            return;
        }
        if(arr[i]<=arr[i+1]){
            checkArray(arr,i+1);

        }else{
            System.out.println("Array is not sorted..");
            return;
        }
    }
    public static void main(String args[]){
        int[] arr={2,4,7,10,21,32,52,63,73,82,92};
        int i=0;
        checkArray(arr,i);
    }
}

