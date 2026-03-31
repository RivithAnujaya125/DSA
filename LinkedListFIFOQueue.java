// LinkedListFIFOQueue
// Queue implemented using a singly linked list with head and tail pointers
public class LinkedListFIFOQueue {

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head; // front of queue
    private Node tail; // rear of queue
    private int size;

    public LinkedListFIFOQueue() {
        head = null;
        tail = null;
        size = 0;
    }

    // O(1) - insert at tail
    public void enqueue(int data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // O(1) - remove from head
    public int dequeue() {
        if (isEmpty()) throw new RuntimeException("Queue is empty");
        int data = head.data;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return data;
    }

    public int peek() {
        if (isEmpty()) throw new RuntimeException("Queue is empty");
        return head.data;
    }

    public boolean isEmpty() { return head == null; }
    public int size()        { return size; }

    public void display() {
        System.out.print("Queue (front -> rear): ");
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LinkedListFIFOQueue queue = new LinkedListFIFOQueue();

        queue.enqueue(100);
        queue.enqueue(200);
        queue.enqueue(300);
        queue.display();

        System.out.println("Front: " + queue.peek());       // 100
        System.out.println("Dequeue: " + queue.dequeue());  // 100
        System.out.println("Dequeue: " + queue.dequeue());  // 200
        queue.display();

        queue.enqueue(400);
        queue.display();

        System.out.println("Size: " + queue.size()); // 2
    }
}
