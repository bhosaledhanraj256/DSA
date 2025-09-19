import java.util.*;
public class CreateLinkedList {
    public static void main(String args[]){

    LinkedList<String> ListOfMembers = new LinkedList<String>();
    ListOfMembers.addFirst("Dhnaraj");
    ListOfMembers.addLast("Bhimrao");
    System.out.println(ListOfMembers);

    ListOfMembers.addLast("Bhosale");
    ListOfMembers.addLast("Dj ");
    ListOfMembers.addLast("Alok");
    int i= 2;
    System.out.println(ListOfMembers);
    System.out.println(ListOfMembers.get(i));
    ListOfMembers.remove(1);
    System.out.println(ListOfMembers);
   
}
}
