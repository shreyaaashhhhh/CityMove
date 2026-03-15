package citymove.datastructures;

public class HeapDS {

    static final int MAX = 100;

    int[] heap = new int[MAX];
    int size;

    public HeapDS() {
        size = 0;
    }

    // INSERT
    public void insert(int value) {

        if (size == MAX) {
            System.out.println("Heap is full");
            return;
        }

        heap[size] = value;
        int i = size;
        size++;

        // Bubble up to maintain max-heap property
        while (i != 0 && heap[(i - 1) / 2] < heap[i]) {
            int temp = heap[i];
            heap[i] = heap[(i - 1) / 2];
            heap[(i - 1) / 2] = temp;
            i = (i - 1) / 2;
        }

        System.out.println("Inserted: " + value);
    }

    // DELETE ROOT (highest priority)
    public void delete() {

        if (size == 0) {
            System.out.println("Heap is empty");
            return;
        }

        System.out.println("Deleted (handled): " + heap[0]);

        heap[0] = heap[size - 1];
        size--;

        heapify(0);
    }

    // HEAPIFY DOWN
    void heapify(int i) {

        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < size && heap[left] > heap[largest])
            largest = left;

        if (right < size && heap[right] > heap[largest])
            largest = right;

        if (largest != i) {
            int temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;
            heapify(largest);
        }
    }

    // DISPLAY
    public void display() {

        if (size == 0) {
            System.out.println("Heap is empty");
            return;
        }

        System.out.println("Heap elements (by priority):");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
}
