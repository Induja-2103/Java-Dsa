package LinkedList;


public class SinglyLL {
    Node head=null;
    //insert in beginning
    void inBegin(int data) {
        Node newNode=new Node(data);
        newNode.next=head;
        head=newNode;
    }
    
    void inLast(int data) {
    	Node newNode=new Node(data);
    	Node current=head;
    	if(head==null) {
    		head=newNode;
    	}
        while(current.next!=null) {
           
            current=current.next;
        }
        current.next=newNode;
    }
    
    void atPosition(int data) {
        Node newNode = new Node(data);
        int position = 2;

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        int count = 1;
        while (temp != null && count < position - 1) {
            temp = temp.next;
            count++;
        }

        if (temp == null) {
            System.out.println("Position out of bounds");
            return;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }
    
    
    void delete(int data) {
    	if(head==null) {
    		System.out.println("LinkedList is empty");
    	}
    	Node current=head;
    	while(current.next!=null && current.next.data!=data) {
    		current=current.next;
    	}
    	if(current.next==null) {
    		System.out.println("element not found");
    	}
    	current.next=current.next.next;
    	
    }
    
    void sort(){
    	Node current=head;
    	while(current.next!=null) {
    		if(current.data>=current.next.data) {
    		int temp=current.data;
    			current.data=current.next.data;
    			current.next.data=temp;
    		}
    		else {
    			current=current.next;
    		}
    	}
    	
    }
    void size(){
    	Node current=head;
    	int count=1;
    	while(current.next!=null) {
    		count++;
    		current=current.next;
    	}
    	System.out.println(count);
    }
    
    void search(){
    	Node current=head;
    	int n=25;
    	
    }
    void display() {
        if(head==null) {
            System.out.println("Empty Linked List");
            return;
        }
        Node current=head;
        while(current.next!=null) {
            System.out.print(current.data+" ---> ");
            current=current.next;
        }
        System.out.println(current.data);
    }
}

