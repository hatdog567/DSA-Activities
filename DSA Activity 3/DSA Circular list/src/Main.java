class CircularNode {
    int data;
    CircularNode next;

    CircularNode(int data) {
        this.data = data;
    }
}

class CircularLinkedList {
    CircularNode head;

    // Traversal
    void printList() {
        if (head == null) return;

        CircularNode curr = head;
        do {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        } while (curr != head);
        System.out.println("(back to head)");
    }

    // Insert at end
    void insertAtEnd(int data) {
        CircularNode newNode = new CircularNode(data);
        if (head == null) {
            head = newNode;
            head.next = head; // point to itself
            return;
        }

        CircularNode curr = head;
        while (curr.next != head) {
            curr = curr.next;
        }

        curr.next = newNode;
        newNode.next = head;
    }

    // Insert at beginning
    void insertAtBeginning(int data) {
        CircularNode newNode = new CircularNode(data);
        if (head == null) {
            head = newNode;
            head.next = head;
            return;
        }

        CircularNode curr = head;
        while (curr.next != head) curr = curr.next;

        newNode.next = head;
        curr.next = newNode;
        head = newNode;
    }

    // Delete by value
    void delete(int value) {
        if (head == null) return;

        CircularNode curr = head, prev = null;
        do {
            if (curr.data == value) {
                if (prev != null) prev.next = curr.next;
                else { // deleting head
                    CircularNode last = head;
                    while (last.next != head) last = last.next;
                    head = head.next;
                    last.next = head;
                }
                return;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != head);
    }

    // Search
    boolean search(int value) {
        if (head == null) return false;

        CircularNode curr = head;
        do {
            if (curr.data == value) return true;
            curr = curr.next;
        } while (curr != head);
        return false;
    }

    // Update
    void update(int oldValue, int newValue) {
        if (head == null) return;

        CircularNode curr = head;
        do {
            if (curr.data == oldValue) {
                curr.data = newValue;
                return;
            }
            curr = curr.next;
        } while (curr != head);
    }

    // Merge another CLL (at end)
    void merge(CircularLinkedList other) {
        if (other.head == null) return; // nothing to merge

        if (head == null) {
            head = other.head;
            return;
        }

        // Find last node of this list
        CircularNode last = head;
        while (last.next != head) last = last.next;

        // Find last node of other list
        CircularNode lastOther = other.head;
        while (lastOther.next != other.head) lastOther = lastOther.next;

        // Connect the two lists
        last.next = other.head;
        lastOther.next = head; // maintain circularity
    }
}

public class Main {
    public static void main(String[] args) {
        CircularLinkedList cll = new CircularLinkedList();
        cll.insertAtEnd(10);
        cll.insertAtEnd(20);
        cll.insertAtEnd(30);
        cll.insertAtBeginning(5);

        System.out.print("Circular List: ");
        cll.printList();

        cll.delete(20);
        System.out.print("After deletion: ");
        cll.printList();

        cll.update(10, 15);
        System.out.print("After update: ");
        cll.printList();

        System.out.println("Search 30: " + cll.search(30));

        CircularLinkedList cll1 = new CircularLinkedList();
        cll1.insertAtEnd(10);
        cll1.insertAtEnd(20);

        CircularLinkedList cll2 = new CircularLinkedList();
        cll2.insertAtEnd(30);
        cll2.insertAtEnd(40);

        System.out.print("CLL1: ");
        cll1.printList();

        System.out.print("CLL2: ");
        cll2.printList();

        cll1.merge(cll2);

        System.out.print("After merge: ");
        cll1.printList();
    }
}
