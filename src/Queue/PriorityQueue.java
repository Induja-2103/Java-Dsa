package Queue;
public class PriorityQueue{
	
	   
	        int capacity = 5;
	        int[] data = new int[capacity];
	        int size = 0;
	        boolean isFull() {
	            return size == capacity;
	        }
	        boolean isEmpty() {
	            return size == 0;
	        }
	        void insert(int value) {
	            if (isFull()) {
	                System.out.println("Queue is full!");
	                return;
	            }
	            int i;
	            for (i = size - 1; i >= 0 && data[i] > value; i--) {
	                data[i + 1] = data[i];
	            }
	            data[i + 1] = value;
	            size++;
	            System.out.println("Inserted: " + value);
	        }
	        void remove() {
	            if (isEmpty()) {
	                System.out.println("Queue is empty!");
	                return;
	            }
	            System.out.println("Removed: " + data[0]);
	            for (int i = 1; i < size; i++) {
	                data[i - 1] = data[i];
	            }
	            size--;
	        }
	        void display() {
	            if (isEmpty()) {
	                System.out.println("Queue is empty!");
	                return;
	            }
	            System.out.print("Priority Queue: ");
	            for (int i = 0; i < size; i++) {
	                System.out.print(data[i] + " ");
	            }
	            System.out.println();
	        }
	    

	    public static void main(String[] args) {
	        PriorityQueue pq = new PriorityQueue();

	        pq.insert(30);
	        pq.insert(10);
	        pq.insert(20);
	        pq.display();

	        pq.remove();
	        pq.display();
	    }
	}

