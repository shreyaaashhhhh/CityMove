package citymove.datastructures;

public class QueueDS {

    static final int MAX = 100;

    int[] a = new int[MAX];
    int front, rear;

    public QueueDS() {
        front = -1;
        rear = -1;
    }

    // ENQUEUE
    public void enqueue(int n) {

        if (rear == MAX - 1) {
            System.out.println("Queue is full");
            return;
        }

        if (front == -1 && rear == -1) {
            front = 0;
            rear = 0;
        } else {
            rear++;
        }

        a[rear] = n;
        System.out.println("Inserted element: " + n);
    }

    // DEQUEUE
    public void dequeue() {

        if (front == -1 && rear == -1) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Deleted element: " + a[front]);

        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front++;
        }
    }

    // DISPLAY
    public void display() {

        if (front == -1 && rear == -1) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("Queue elements:");
        for (int i = front; i <= rear; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
}
