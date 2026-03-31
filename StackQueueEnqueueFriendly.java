import java.util.Stack;

// StackQueue - Enqueue Friendly
// Uses two stacks; enqueue is O(1), dequeue is O(n)
public class StackQueueEnqueueFriendly {

    private Stack<Integer> inbox  = new Stack<>();
    private Stack<Integer> outbox = new Stack<>();

    // O(1)
    public void enqueue(int data) {
        inbox.push(data);
    }

    // O(n) worst case, O(1) amortized
    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }

        if (outbox.isEmpty()) {
            while (!inbox.isEmpty()) {
                outbox.push(inbox.pop());
            }
        }

        return outbox.pop();
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }

        if (outbox.isEmpty()) {
            while (!inbox.isEmpty()) {
                outbox.push(inbox.pop());
            }
        }

        return outbox.peek();
    }

    public boolean isEmpty() {
        return inbox.isEmpty() && outbox.isEmpty();
    }

    public int size() {
        return inbox.size() + outbox.size();
    }

    public static void main(String[] args) {
        StackQueueEnqueueFriendly queue = new StackQueueEnqueueFriendly();

        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);

        System.out.println("Front: " + queue.peek());      // 1
        System.out.println("Dequeue: " + queue.dequeue()); // 1
        System.out.println("Dequeue: " + queue.dequeue()); // 2

        queue.enqueue(4);
        System.out.println("Dequeue: " + queue.dequeue()); // 3
        System.out.println("Dequeue: " + queue.dequeue()); // 4
        System.out.println("Empty: " + queue.isEmpty());   // true
    }
}
