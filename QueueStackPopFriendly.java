import java.util.LinkedList;
import java.util.Queue;

// QueueStack - Pop Friendly
// Uses two queues; pop is O(1), push is O(n)
public class QueueStackPopFriendly {

    private Queue<Integer> q1 = new LinkedList<>();
    private Queue<Integer> q2 = new LinkedList<>();

    // O(n) - enqueue to q2, then move all of q1 into q2, then swap
    public void push(int data) {
        q2.add(data);

        while (!q1.isEmpty()) {
            q2.add(q1.poll());
        }

        // swap so q1 always holds elements in stack order
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    // O(1) - front of q1 is always the top of stack
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return q1.poll();
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return q1.peek();
    }

    public boolean isEmpty() {
        return q1.isEmpty();
    }

    public int size() {
        return q1.size();
    }

    public static void main(String[] args) {
        QueueStackPopFriendly stack = new QueueStackPopFriendly();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top: " + stack.peek());   // 30
        System.out.println("Pop: " + stack.pop());    // 30
        System.out.println("Pop: " + stack.pop());    // 20
        System.out.println("Size: " + stack.size());  // 1
    }
}
