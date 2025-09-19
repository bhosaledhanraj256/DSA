import java.util.*;
public class Q1_sumOfNatuealNo{
    public static void SumOfNatural(int i, int Reach, int sum){
        if(i==Reach){
            sum+=i;
            System.out.println(sum);
            return;
        }
        sum += i;
        SumOfNatural(i+1, Reach, sum);
        System.out.println(i);
    }
    public static void main(String args[]){
        SumOfNatural(0, 5, 0);
       
    }
}