import java.util.*;
public class FindingFrom2D {
    public static int[] search (int [][]arr,int target){

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]==target){
                    return new int[]{i,j};
                }
            }
        }        
        return new int[] {-1,-1};
    }
    // Make another class to identify the lowest no in the 2D array
    public static int mininInt(int [][]arr){
        int minNo=arr[0][0];
         for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]<=minNo){
                    minNo=arr[i][j];
                }
            }
        }
        return minNo;
    }
    public static void main(String args[]){
        int arr[][] ={
            {2,5,3,63,77,33,53,67},
            {54,34,65,32,56,45},
            {22,43,23,12,93},
            {85,52,78,90,39}
        };
          int target = 12;
        int ans[]= search(arr,target);
        if(ans[0]==-1){
            System.out.println("Element was not found in the 2D array.");
        }else{
            System.out.println("Element was found at index: ("+ans[0]+" , "+ans[1]+")");
        }

        int minimum = mininInt(arr);
        System.out.println("Minimum element in array is: "+minimum);
    }

}
