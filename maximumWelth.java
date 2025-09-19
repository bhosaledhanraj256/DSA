import java.util.*;
public class maximumWelth{
    public static int maximumWelth(int [][]customers){
        int Max=0;
        for(int i=0; i<customers.length;i++){
            int ans=0;
            for(int j=0; j<customers[i].length;j++){
              ans+=customers[i][j];
            }
            if(ans>Max){
              Max = ans;
            }
        }
        return Max;
    }
    public static void main(String args[]){
        int  customer1[][]={
            {2,5,3},
            {8,6,7},
            {2,5,7}
        };
        int  customer2[][]={
            {2,7,3},
            {8,1,7},
            {4,5,7}
        };
        System.out.println("The maximum amount of customer 1 is:"+maximumWelth(customer1));
        System.out.println("The maximum amount of customer 2 is:"+maximumWelth(customer2));
        
    }
}