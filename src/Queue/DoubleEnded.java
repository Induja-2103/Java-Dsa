package Queue;

	public class DoubleEnded{
		
			int size=0;
		    int front=-1, rear=-1;
		    int capacity=5;
		    int arr[]=new int[capacity];
		    boolean isEmpty() {
		    	return(size==0)?true:false;
		    }
		    
		    boolean isFull() {
		    	return(size==capacity)?true:false;
		    }
		    
		void add(int data) {
			if(isFull()) {
				System.out.println("Overflow");
				return;
			}
			if(isEmpty()) {
				front=rear=0;
			}
			else {
				rear=(rear+1)%capacity;
			}
			arr[rear]=data;
			size++;
			return;
		}
		void addFirst(int data) {
			if(isFull()) {
				System.out.println("Overflow");
				return;
			}
			if(isEmpty()) {
				front=rear=0;
			}
			else {
				front=(front-1+capacity)%capacity;
			}
			arr[front]=data;
			size++;
		}
		
		int poll() {
			if(isEmpty()) {
				System.out.println("UnderFlow");
				return 0;
			}
			int data=arr[front];
			if(front==rear) {
				front=rear=-1;
				return data;
			}
			front=(front+1)%capacity;
			size--;
			return data;
		}
		int pollLast() {
			if(isEmpty()) {
				System.out.println("UnderFlow");
				return 0;
			}
			int data=arr[rear];
			if(front==rear) {
				front=rear=-1;
				return data;
			}
			rear=(rear-1+capacity)%capacity;
			size--;
			return data;
		}
		 void display() {
		        if (isEmpty()) {
		            System.out.println("Queue is empty");
		            return;
		        }
		        System.out.print("Queue: ");
		        int i = front;
		        for (int count = 0; count < size; count++) {
		            System.out.print(arr[i] + " ");
		            i = (i + 1) % capacity;
		        }
		        System.out.println();
		    }
		 
		 void min(int data) {
			 
		 }
		public static void main(String[] args) {
			DoubleEnded de=new DoubleEnded();
			de.add(5);
			de.add(0);
			de.display();
			de.addFirst(1);
			de.addFirst(10);
			de.add(4);
			de.pollLast();
			de.poll();
			de.display();
		}
	}
