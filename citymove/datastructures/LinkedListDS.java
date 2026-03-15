package citymove.datastructures;

public class LinkedListDS {

    Node start;

    public LinkedListDS() {
        start = null;
    }

    // INSERT AT END
    public void insertEnd(int n) {

        Node newNode = new Node(n);

        if (start == null) {
            start = newNode;
            return;
        }

        Node ptr = start;
        while (ptr.next != null) {
            ptr = ptr.next;
        }
        ptr.next = newNode;
    }

    // INSERT AT BEGINNING
    public void insertBeg(int n) {

        Node newNode = new Node(n);
        newNode.next = start;
        start = newNode;
    }

    // DELETE FROM BEGINNING
    public void deleteBeg() {

        if (start == null) {
            System.out.println("List is empty");
            return;
        }

        System.out.println("Deleted element: " + start.data);
        start = start.next;
    }

    // DISPLAY
    public void display() {

        if (start == null) {
            System.out.println("List is empty");
            return;
        }

        Node ptr = start;
        while (ptr != null) {
            System.out.print(ptr.data + " -> ");
            ptr = ptr.next;
        }
        System.out.println("null");
    }
}
