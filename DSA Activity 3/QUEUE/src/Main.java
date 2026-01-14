public class Main {

    // queue array (fixed size)
    int queue[] = new int[5];

    // front starts at 0, rear starts at -1
    int front = 0;
    int rear = -1;

    // add element to the queue
    void enqueue(int value) {

        // check if queue is already full
        if (rear == 4) {
            System.out.println("Queue is full.");
        } else {
            rear = rear + 1;
            queue[rear] = value;
            System.out.println(value + " inserted into queue.");
        }
    }

    // remove element from the queue
    void dequeue() {

        // check if queue is empty
        if (front > rear) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println(queue[front] + " removed from queue.");
            front = front + 1;
        }
    }

    // show the front element
    void peek() {

        if (front > rear) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println("Front element: " + queue[front]);
        }
    }

    // display all elements in queue
    void display() {

        if (front > rear) {
            System.out.println("Queue is empty.");
        } else {
            System.out.print("Queue elements: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }

    // main method
    public static void main(String[] args) {

         Main q = new Main();

        // testing enqueue
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        // display queue
        q.display();

        // testing dequeue
        q.dequeue();

        // peek front element
        q.peek();

        // display again
        q.display();
    }
}
