import java.util.*;

public class LL{
    Node head;
    class Node{
        Node next;
        String data;
        Node (String data)
        {
            this.data=data;
        this.next = null;
        }
    }
    public void addFirst(String data){
        Node newNode = new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    
    public void printList(){
        if(head==null){
            System.out.println("list is empty.");
            return;
        }
        Node current=head;

        while(current!=null){
            System.out.print(current.data+" -> ");
            current =current.next;
        }System.out.print("null");
    }
    public void addLast(String data){
        Node newNode= new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node current=head;
        while(current.next!=null){

            current=current.next;
        }
        current.next=newNode;
    }
    // remove the Nodes from last and first

    public void RemoveLast(){
        // remove the last elemnent. from the list
        if(head==null){
            System.out.println("list is empty");
        }
        Node current= head;
        while(current.next.next!= null){
            current= current.next;

        }current.next=null;
    }
    public void RemoveFirst(){
        if(head==null){
            System.out.println("list is empty");
            return ;
        }
        head=head.next;
    }

    public static void main(String args[]){
        LL list = new LL();
        list.addFirst("Dhanraj");
        list.addLast("Bhosale");
        list.addLast("1");
        list.addLast("2");
        list.addLast("3");
        list.RemoveFirst();
        list.RemoveLast();
        list.RemoveLast();
        list.printList();
    }
}