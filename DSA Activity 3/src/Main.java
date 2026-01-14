class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class SinglyLinkedList {
    Node head;

    // Traversal
    void printList() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    // Insert at beginning
    void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Insert at end
    void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = newNode;
    }

    // Insert at specific position (0-based)
    void insertAtPosition(int data, int position) {
        if (position == 0) {
            insertAtBeginning(data);
            return;
        }

        Node newNode = new Node(data);
        Node curr = head;
        for (int i = 0; i < position - 1 && curr != null; i++) {
            curr = curr.next;
        }

        if (curr == null) {
            System.out.println("Position out of bounds");
            return;
        }

        newNode.next = curr.next;
        curr.next = newNode;
    }

    // Delete by value
    void delete(int value) {
        if (head == null) return;

        if (head.data == value) {
            head = head.next;
            return;
        }

        Node curr = head;
        while (curr.next != null && curr.next.data != value) {
            curr = curr.next;
        }

        if (curr.next != null) {
            curr.next = curr.next.next;
        }
    }

    // Search by value
    boolean search(int value) {
        Node curr = head;
        while (curr != null) {
            if (curr.data == value) return true;
            curr = curr.next;
        }
        return false;
    }

    // Update a node value (first occurrence)
    void update(int oldValue, int newValue) {
        Node curr = head;
        while (curr != null) {
            if (curr.data == oldValue) {
                curr.data = newValue;
                return;
            }
            curr = curr.next;
        }
        System.out.println("Value not found");
    }

    // Merge another list at the end
    void merge(SinglyLinkedList other) {
        if (head == null) {
            head = other.head;
            return;
        }

        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = other.head;
    }
}

public class Main {
    public static void main(String[] args) {

        // Create first list
        SinglyLinkedList list1 = new SinglyLinkedList();
        list1.insertAtEnd(10);
        list1.insertAtEnd(20);
        list1.insertAtEnd(30);
        System.out.print("List 1: ");
        list1.printList();

        // Insertion
        list1.insertAtBeginning(5);
        list1.insertAtPosition(15, 2);
        System.out.print("After insertion: ");
        list1.printList();

        // Deletion
        list1.delete(20);
        System.out.print("After deletion: ");
        list1.printList();

        // Search
        System.out.println("Search 30: " + list1.search(30));
        System.out.println("Search 100: " + list1.search(100));

        // Update
        list1.update(15, 17);
        System.out.print("After update: ");
        list1.printList();

        // Merge
        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.insertAtEnd(40);
        list2.insertAtEnd(50);
        list1.merge(list2);
        System.out.print("After merge: ");
        list1.printList();
    }
}
