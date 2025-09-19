public class DoublyLL {
    Node head;

    class Node {
        String data;
        Node next;
        Node prev;

        Node(String data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public void addFirst(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    public void addLast(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        newNode.prev = current;
    }

    public void removeLast() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        if (head.next == null) {
            head = null;
            System.out.println("Head is removed.");
            return;
        }

        Node current = head;
        while (current.next.next != null) {  // stop at second last
            current = current.next;
        }

        current.next = null;  // unlink last node
    }
    public void removeFirst(){
        if(head==null){
            System.out.println("The list is empty.");
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        head=head.next;
    }

    public void PrintList() {
        if (head == null) {
            System.out.println("The list is empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String args[]) {
        DoublyLL List = new DoublyLL();
        List.addFirst("Dhanraj");
        List.addFirst("Name is");
        List.addFirst("My");
        List.addLast("Bhosale");
        List.removeLast();
        List.removeFirst();
        List.PrintList();
    }
}
