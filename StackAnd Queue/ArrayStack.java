import java.util.EmptyStackException;

class ArrayStack {
    private int[] arr;
    private int top;
    private int capacity;

    ArrayStack(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        top = -1;
    }

    public void push(int item) {
        if (top == capacity - 1) throw new StackOverflowError();
        arr[++top] = item;
    }

    public int pop() {
        if (top == -1) throw new EmptyStackException();
        return arr[top--];
    }

    public int peek() {
        if (top == -1) throw new EmptyStackException();
        return arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
    public static void main (String args[]){
         ArrayStack stack = new ArrayStack(5);

        // Pushing elements onto the stack
        stack.push(10);
        
        stack.push(20);
        stack.push(20);
        stack.push(20);
        stack.push(20);
        stack.push(20);
        // Peeking the top element
        
        // Popping elements
        stack.pop();
        stack.pop();

        // Checking if stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty());
    }
    }
