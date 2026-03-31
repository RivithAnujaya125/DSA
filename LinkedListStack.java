// LinkedListStack
// Stack implemented using a singly linked list
public class LinkedListStack {

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;
    private int size;

    public LinkedListStack() {
        top = null;
        size = 0;
    }

    // O(1) - insert at head
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        size++;
    }

    // O(1) - remove from head
    public int pop() {
        if (isEmpty()) throw new RuntimeException("Stack underflow");
        int data = top.data;
        top = top.next;
        size--;
        return data;
    }

    // O(1)
    public int peek() {
        if (isEmpty()) throw new RuntimeException("Stack is empty");
        return top.data;
    }

    public boolean isEmpty() { return top == null; }
    public int size()        { return size; }

    public void display() {
        System.out.print("Stack (top -> bottom): ");
        Node current = top;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LinkedListStack stack = new LinkedListStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();

        System.out.println("Peek: " + stack.peek());   // 30
        System.out.println("Pop: " + stack.pop());     // 30
        System.out.println("Pop: " + stack.pop());     // 20
        stack.display();

        System.out.println("Size: " + stack.size());   // 1
        System.out.println("Empty: " + stack.isEmpty()); // false
    }
}
