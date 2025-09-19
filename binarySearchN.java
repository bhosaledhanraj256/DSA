
import java.util.*;
public class binarySearchN {
    public static int check(int arr[],int Target){
        int start= 0;
        int end = arr.length-1;
        int middle =0;
        
        while(start <= end) {
            middle = start+ (end - start)/2;
            
                    if(Target > arr[middle]){
                        // mid is greater than target then update the start point 
                        start=  middle+1;
                    }
                    else if (Target < arr[middle]) {
                end = middle - 1;
                    }else{
                        return middle;
                    }
            
                }
                return -1;

    }
    public static void main(String args[]){
        int arr[]= {4,23,34,45,56,67,78,89,90};
        int Target=78;
        int ans=check(arr, Target);
        if(ans == -1){
            System.out.println("element was not found");
        }else{
            System.out.println("Element found at index:"+ans);
        }
        
    }
}

