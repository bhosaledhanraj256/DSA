import java.util.*;

public class FirstLInked {
    public static void main(String args[]){
        LinkedList<String> List = new LinkedList<String>();//creating a empty string 

        List.addFirst("A");// Adding a node at start
        List.addLast("Last.");// Adding a node at last
        System.out.println(List.indexOf("Last.")); //check the element. is present or not 
        
        System.out.println(List);//printing a elements in the list
        List.remove("A");//Removes the A from the list
        System.out.println(List);
        List.remove(0);//Removes the element from given  index 
        System.out.println(List);
        List.addLast("First.");// Adding a node at last
        List.addLast("Last.");// Adding a node at last
        System.out.println(List.size());
        List.add("Dhanraj");
        for(int i=List.size()-1;i>=0;i--){
            System.out.print( List.indexOf(i)+"-->");

        }System.out.print("null");

        System.out.println(List);
        
    }
}