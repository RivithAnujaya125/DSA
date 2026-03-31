import java.util.Stack;

// StackQueue - Dequeue Friendly
// Uses two stacks; dequeue is O(1), enqueue is O(n)
public class StackQueueDequeueFriendly {

    private Stack<Integer> inbox  = new Stack<>();
    private Stack<Integer> outbox = new Stack<>();

    // O(n) - move everything to inbox, push new item, restore to outbox
    public void enqueue(int data) {
        while (!outbox.isEmpty()) {
            inbox.push(outbox.pop());
        }

        inbox.push(data);

        while (!inbox.isEmpty()) {
            outbox.push(inbox.pop());
        }
    }

    // O(1)
    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return outbox.pop();
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return outbox.peek();
    }

    public boolean isEmpty() {
        return outbox.isEmpty();
    }

    public int size() {
        return outbox.size();
    }

    public static void main(String[] args) {
        StackQueueDequeueFriendly queue = new StackQueueDequeueFriendly();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Front: " + queue.peek());      // 10
        System.out.println("Dequeue: " + queue.dequeue()); // 10
        System.out.println("Dequeue: " + queue.dequeue()); // 20

        queue.enqueue(40);
        System.out.println("Dequeue: " + queue.dequeue()); // 30
        System.out.println("Dequeue: " + queue.dequeue()); // 40
        System.out.println("Empty: " + queue.isEmpty());   // true
    }
}
