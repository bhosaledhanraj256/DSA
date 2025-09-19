import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        // Create LinkedList of integers
        LinkedList<Integer> list = new LinkedList<>();

        // Insertion
        list.add(10);            // add at end
        list.addFirst(5);        // add at beginning
        list.addLast(20);        // add at end
        list.add(1, 15);         // add at index 1

        // Deletion
        list.remove();           // remove first element
        list.removeFirst();      // remove first
        list.removeLast();       // remove last
        list.remove(Integer.valueOf(15)); // remove specific value

        // Traversal
        System.out.println("List: " + list);

        // Searching
        System.out.println("Contains 20? " + list.contains(20));
        System.out.println("Element at index 0: " + list.get(0));

        // Size
        System.out.println("Size of list: " + list.size());
    }
}
