import java.util.*;

public class LL2 {
    int ListSize = 0;

    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    public void addAtFirst(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            ListSize++;
            return;
        }
        newNode.next = head;
        head = newNode;
        ListSize++;
    }

    public void addLast(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            ListSize++;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        ListSize++;
    }

    public void InsretAtAny(int position, String data) {
        Node newNode = new Node(data);
        if (position < ListSize) {
            int current = 0;
            Node A = head;
            while (current != position) {
                current++;
                A = A.next;
            }
            newNode.next = A.next;
            A.next = newNode;
            ListSize++;
        }
    }

    public void RemoveFirst() {
        if (head == null) {
            System.out.println("List is empty");
            return;

        }
        head = head.next;
        ListSize--;
    }

    public void RemoveLast() {
        if (head == null) {
            System.out.println("the string is empty.");
            return;
        }
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
        ListSize--;
    }

    public void printList() {
        if (head == null) {
            System.out.println("The string is empty.");
            return;
        }
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println(" null ");
        System.out.println("size of list is:" + ListSize);

    }

    // Treverce the list to find the element is in the list or not
    public void checkList(String value) {
        String S1 = value;
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            if (current.data == value) {
                System.out.println("Element is found in a list.");
                return;
            } else {
                current = current.next;
            }
        }
        System.out.println("Element is not found in the List.");
    }

    public static void main(String args[]) {
        LL2 List = new LL2();
        List.addAtFirst("Dhanraj");
        List.addLast("Bhosale");
        List.addLast("is ");
        List.addLast("my ");
        List.addLast("name. ");
        List.InsretAtAny(2, "5");
        List.RemoveFirst();
        List.RemoveLast();

        List.checkList("Dharaj");
        List.printList();
    }
}