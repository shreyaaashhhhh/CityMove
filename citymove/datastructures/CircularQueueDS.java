package citymove.datastructures;

public class CircularQueueDS {
    static final int MAX = 100;

    int[] a = new int[MAX];
    int front, rear;

    public CircularQueueDS() {
        front = -1;
        rear = -1;
    }

    // CHECK IF FULL
    public boolean isFull() {
        return (front == 0 && rear == MAX - 1) || (rear == (front - 1) % (MAX - 1));
    }

    // CHECK IF EMPTY
    public boolean isEmpty() {
        return front == -1;
    }

    // ENQUEUE - Fixed: proper circular wrap-around
    public void enqueue(int n) {

        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }

        if (front == -1) {
            // First element
            front = 0;
            rear = 0;
        } else if (rear == MAX - 1 && front != 0) {
            // Wrap rear around to beginning
            rear = 0;
        } else {
            rear++;
        }

        a[rear] = n;
        System.out.println("Inserted element: " + n);
    }

    // DEQUEUE
    public void dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Deleted element: " + a[front]);

        if (front == rear) {
            // Last element removed
            front = -1;
            rear = -1;
        } else if (front == MAX - 1) {
            // Wrap front around
            front = 0;
        } else {
            front++;
        }
    }

    // DISPLAY
    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Circular Queue elements:");
        if (front <= rear) {
            for (int i = front; i <= rear; i++) {
                System.out.print(a[i] + " ");
            }
        } else {
            for (int i = front; i < MAX; i++) {
                System.out.print(a[i] + " ");
            }
            for (int i = 0; i <= rear; i++) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println();
    }
}
