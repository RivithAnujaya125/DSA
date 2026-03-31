// CircularDoublyLinkedList
public class CircularDoublyLinkedList {

    private static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public CircularDoublyLinkedList() {
        head = null;
        size = 0;
    }

    // O(1)
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            newNode.next = newNode;
            newNode.prev = newNode;
            head = newNode;
        } else {
            Node tail = head.prev;
            newNode.next = head;
            newNode.prev = tail;
            tail.next = newNode;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    // O(1) - tail is head.prev
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            newNode.next = newNode;
            newNode.prev = newNode;
            head = newNode;
        } else {
            Node tail = head.prev;
            tail.next = newNode;
            newNode.prev = tail;
            newNode.next = head;
            head.prev = newNode;
        }
        size++;
    }

    // O(1)
    public int removeFirst() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        int data = head.data;
        if (size == 1) {
            head = null;
        } else {
            Node tail = head.prev;
            head = head.next;
            head.prev = tail;
            tail.next = head;
        }
        size--;
        return data;
    }

    // O(1)
    public int removeLast() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        Node tail = head.prev;
        int data = tail.data;
        if (size == 1) {
            head = null;
        } else {
            Node newTail = tail.prev;
            newTail.next = head;
            head.prev = newTail;
        }
        size--;
        return data;
    }

    // O(n)
    public boolean remove(int data) {
        if (isEmpty()) return false;
        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current.data == data) {
                if (current == head) { removeFirst(); return true; }
                if (current == head.prev) { removeLast(); return true; }
                current.prev.next = current.next;
                current.next.prev = current.prev;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean contains(int data) {
        if (isEmpty()) return false;
        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current.data == data) return true;
            current = current.next;
        }
        return false;
    }

    public int size()        { return size; }
    public boolean isEmpty() { return head == null; }

    public void display() {
        if (isEmpty()) { System.out.println("List is empty"); return; }
        System.out.print("Circular: ");
        Node current = head;
        for (int i = 0; i < size; i++) {
            System.out.print(current.data);
            if (i < size - 1) System.out.print(" <-> ");
            current = current.next;
        }
        System.out.println(" (-> back to " + head.data + ")");
    }

    public static void main(String[] args) {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addFirst(5);
        list.display(); // 5 <-> 10 <-> 20 <-> 30

        System.out.println("Remove first: " + list.removeFirst()); // 5
        System.out.println("Remove last: " + list.removeLast());   // 30
        list.display();

        list.remove(20);
        list.display();

        System.out.println("Contains 10: " + list.contains(10)); // true
        System.out.println("Contains 99: " + list.contains(99)); // false
    }
}
