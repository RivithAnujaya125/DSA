import java.util.LinkedList;
import java.util.Queue;

// QueueStack - Push Friendly
// Uses two queues; push is O(1), pop is O(n)
public class QueueStackPushFriendly {

    private Queue<Integer> q1 = new LinkedList<>();
    private Queue<Integer> q2 = new LinkedList<>();

    // O(1) - just enqueue to q1
    public void push(int data) {
        q1.add(data);
    }

    // O(n) - move all except last from q1 to q2, then swap
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        while (q1.size() > 1) {
            q2.add(q1.poll());
        }

        int top = q1.poll();

        // swap q1 and q2
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;

        return top;
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        while (q1.size() > 1) {
            q2.add(q1.poll());
        }

        int top = q1.peek();
        q2.add(q1.poll());

        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;

        return top;
    }

    public boolean isEmpty() {
        return q1.isEmpty();
    }

    public int size() {
        return q1.size();
    }

    public static void main(String[] args) {
        QueueStackPushFriendly stack = new QueueStackPushFriendly();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top: " + stack.peek());   // 30
        System.out.println("Pop: " + stack.pop());    // 30
        System.out.println("Pop: " + stack.pop());    // 20
        System.out.println("Size: " + stack.size());  // 1
    }
}
