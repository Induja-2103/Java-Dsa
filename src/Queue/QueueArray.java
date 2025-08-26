package Queue;

public class QueueArray {
    int[] queue;     
    int front;       
    int rear;        
    int capacity;    

    
    QueueArray(int size) {
        queue = new int[size];
        capacity = size;
        front = 0;
        rear = -1;
    }
    boolean isFull() {
        return rear == capacity - 1;
    }
    boolean isEmpty() {
        return front > rear;
    }
    void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot insert " + data);
            return;
        }
        rear++;
        queue[rear] = data;
        System.out.println("Enqueued: " + data);
    }
    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return -1;
        }
        int data = queue[front];
        front++;
        System.out.println("Dequeued: " + data);
        return data;
    }

    int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return queue[front];
    }
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }

    
    public static void main(String[] args) {
        Queue q = new Queue(5);

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.display();  

        q.dequeue();  
        q.display();  

        System.out.println("Front element is: " + q.peek()); 
    }
}
