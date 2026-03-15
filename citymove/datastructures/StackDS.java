package citymove.datastructures;

public class StackDS {

    static final int MAX = 100;
    int[] a = new int[MAX];
    int top;

    public StackDS() {
        top = -1;
    }

    // PUSH
    public void push(int n) {

        if (top == MAX - 1) {
            System.out.println("Stack is full");
            return;
        }

        top++;
        a[top] = n;
        System.out.println("Pushed: " + n);
    }

    // POP - returns value so callers can use it
    public int pop() {

        if (top == -1) {
            System.out.println("Stack is empty. Nothing to undo.");
            return -1;
        }

        int val = a[top];
        System.out.println("Popped: " + val);
        top--;
        return val;
    }

    // PEEK
    public int peek() {

        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }

        System.out.println("Top element: " + a[top]);
        return a[top];
    }

    // IS EMPTY
    public boolean isEmpty() {
        return top == -1;
    }

    // DISPLAY
    public void display() {

        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Stack elements (top to bottom):");
        for (int i = top; i >= 0; i--) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
}
