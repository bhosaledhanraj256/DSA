import java.util.*;
public class linearsearch{
    public static int search(int arr[], int Target){
        if (arr.length==0){
            return -1;
        }
        for(int i=0; i<arr.length;i++){
            int Element= arr[i];
            if(Element==Target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[]={1,4,2,45,67,44,87,54,34,78,99};
        
        int ans = search(arr, 9);
        if(ans!= -1){
            System.out.println("The element is found at index "+ans);
        }
        else{
            System.out.println("The element is not found in the array ,Try again...");
        }
    }
}