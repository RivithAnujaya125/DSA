// DoublyLinkedList
public class DoublyLinkedList {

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
    private Node tail;
    private int size;

    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // O(1)
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    // O(1)
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    // O(n)
    public void addAt(int index, int data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        if (index == 0)    { addFirst(data); return; }
        if (index == size) { addLast(data);  return; }

        Node newNode = new Node(data);
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        Node prevNode = current.prev;
        prevNode.next = newNode;
        newNode.prev = prevNode;
        newNode.next = current;
        current.prev = newNode;
        size++;
    }

    // O(1)
    public int removeFirst() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        int data = head.data;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
        return data;
    }

    // O(1)
    public int removeLast() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        int data = tail.data;
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        return data;
    }

    // O(n)
    public boolean remove(int data) {
        Node current = head;
        while (current != null) {
            if (current.data == data) {
                if (current == head) { removeFirst(); return true; }
                if (current == tail) { removeLast();  return true; }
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
        Node current = head;
        while (current != null) {
            if (current.data == data) return true;
            current = current.next;
        }
        return false;
    }

    public int size()    { return size; }
    public boolean isEmpty() { return head == null; }

    public void displayForward() {
        Node current = head;
        System.out.print("Forward:  null <-> ");
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" <-> ");
            current = current.next;
        }
        System.out.println(" <-> null");
    }

    public void displayBackward() {
        Node current = tail;
        System.out.print("Backward: null <-> ");
        while (current != null) {
            System.out.print(current.data);
            if (current.prev != null) System.out.print(" <-> ");
            current = current.prev;
        }
        System.out.println(" <-> null");
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addFirst(5);
        list.addAt(2, 15);
        list.displayForward();   // 5 <-> 10 <-> 15 <-> 20 <-> 30
        list.displayBackward();

        System.out.println("Remove first: " + list.removeFirst()); // 5
        System.out.println("Remove last: " + list.removeLast());   // 30
        list.displayForward();

        list.remove(15);
        list.displayForward();
    }
}
