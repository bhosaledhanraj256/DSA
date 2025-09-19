public class recursion {
     static void recursion(int[] arr,int Target,int low,int high){

         if(arr.length<1){
             System.out.println("array is empty");
             return;
            }
        if(low>high){
            System.out.println("element is not found..");
            return;
        }
        int mid=low+(high-low)/2;

        if(mid == Target){
            System.out.println(Target+" is found: "+ mid);
            return;
        }else if(Target<mid){
            
            recursion(arr, Target, low,mid-1);
        }else{
            
            recursion(arr, Target, high,mid+1);
        }

        
    }
    public static void main(String args[]){
        int[]arr={3,8,9,34,65,76};
        
        int Target=78;
        
        
        recursion(arr, Target,0 , Target);
        
        
    }
}
