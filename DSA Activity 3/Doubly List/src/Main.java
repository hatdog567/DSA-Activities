class DoublyNode {
    int data;
    DoublyNode prev;
    DoublyNode next;

    DoublyNode(int data) {
        this.data = data;
    }
}

class DoublyLinkedList {
    DoublyNode head;

    // Traversal forward
    void printForward() {
        System.out.print("null <- ");
        DoublyNode curr = head;
        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    // Traversal backward
    void printBackward() {
        System.out.print("null <- ");
        if (head == null) return;

        DoublyNode curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }

        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.prev;
        }
        System.out.println("null");
    }

    // Insert at beginning
    void insertAtBeginning(int data) {
        DoublyNode newNode = new DoublyNode(data);
        newNode.next = head;
        if (head != null) head.prev = newNode;
        head = newNode;
    }

    // Insert at end
    void insertAtEnd(int data) {
        DoublyNode newNode = new DoublyNode(data);
        if (head == null) {
            head = newNode;
            return;
        }

        DoublyNode curr = head;
        while (curr.next != null) curr = curr.next;

        curr.next = newNode;
        newNode.prev = curr;
    }

    // Delete by value
    void delete(int value) {
        DoublyNode curr = head;
        while (curr != null && curr.data != value) {
            curr = curr.next;
        }

        if (curr == null) return;

        if (curr.prev != null) curr.prev.next = curr.next;
        else head = curr.next; // deleting head

        if (curr.next != null) curr.next.prev = curr.prev;
    }

    // Search
    boolean search(int value) {
        DoublyNode curr = head;
        while (curr != null) {
            if (curr.data == value) return true;
            curr = curr.next;
        }
        return false;
    }

    // Update
    void update(int oldValue, int newValue) {
        DoublyNode curr = head;
        while (curr != null) {
            if (curr.data == oldValue) {
                curr.data = newValue;
                return;
            }
            curr = curr.next;
        }
    }

    void merge(DoublyLinkedList other) {
        if (other.head == null) return; // nothing to merge

        if (head == null) {
            head = other.head;
            return;
        }

        // Find last node of this list
        DoublyNode last = head;
        while (last.next != null) last = last.next;

        // Connect the two lists
        last.next = other.head;
        other.head.prev = last; // maintain prev link
    }
}

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList dll1 = new DoublyLinkedList();
        dll1.insertAtEnd(10);
        dll1.insertAtEnd(20);

        DoublyLinkedList dll2 = new DoublyLinkedList();
        dll2.insertAtEnd(30);
        dll2.insertAtEnd(40);

        System.out.print("DLL1 forward: ");
        dll1.printForward();
        System.out.print("DLL1 backward: ");
        dll1.printBackward();

        System.out.print("DLL2 forward: ");
        dll2.printForward();
        System.out.print("DLL2 backward: ");
        dll2.printBackward();

// Merge dll2 into dll1
        dll1.merge(dll2);

        System.out.print("After merge forward: ");
        dll1.printForward();
        System.out.print("After merge backward: ");
        dll1.printBackward();
    }
}
