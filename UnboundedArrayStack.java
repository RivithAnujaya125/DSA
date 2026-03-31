// Unbounded Array Stack
// Dynamically grows on push and shrinks on pop
public class UnboundedArrayStack {

    private int[] data;
    private int top;
    private int capacity;

    private static final int INITIAL_CAPACITY = 4;

    public UnboundedArrayStack() {
        capacity = INITIAL_CAPACITY;
        data = new int[capacity];
        top = -1;
    }

    // doubles the array when full
    private void grow() {
        int newCapacity = capacity * 2;
        int[] newData = new int[newCapacity];
        for (int i = 0; i < capacity; i++) {
            newData[i] = data[i];
        }
        data = newData;
        capacity = newCapacity;
        System.out.println("[Grow] capacity -> " + capacity);
    }

    // halves the array when it's only 1/4 full (prevents thrashing)
    private void shrink() {
        if (capacity > INITIAL_CAPACITY && (top + 1) <= capacity / 4) {
            int newCapacity = capacity / 2;
            int[] newData = new int[newCapacity];
            for (int i = 0; i <= top; i++) {
                newData[i] = data[i];
            }
            data = newData;
            capacity = newCapacity;
            System.out.println("[Shrink] capacity -> " + capacity);
        }
    }

    // O(1) amortized
    public void push(int value) {
        if (top + 1 == capacity) {
            grow();
        }
        data[++top] = value;
    }

    // O(1) amortized
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack underflow");
        }
        int value = data[top--];
        shrink();
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return data[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }

    public int getCapacity() {
        return capacity;
    }

    public static void main(String[] args) {
        UnboundedArrayStack stack = new UnboundedArrayStack();

        System.out.println("--- Pushing 10 elements ---");
        for (int i = 1; i <= 10; i++) {
            stack.push(i * 10);
            System.out.println("Pushed: " + (i * 10) + " | Size: " + stack.size() + " | Capacity: " + stack.getCapacity());
        }

        System.out.println("\n--- Popping all elements ---");
        while (!stack.isEmpty()) {
            System.out.println("Popped: " + stack.pop() + " | Size: " + stack.size() + " | Capacity: " + stack.getCapacity());
        }
    }
}
