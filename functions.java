import java.util.*;

public class functions {
    public static int MyName(){
        System.out.println("Enter the name of student:");
        Scanner sc =new Scanner(System.in);
        String name=sc.nextLine();
        System.out.println("The name of student is:"+name);
        
        return 0;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        MyName();
        
    }

}
