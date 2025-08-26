package LinkedList;
class CNode {
    int data;
    CNode next;
}

class CircularSLL {
    CNode head = null;
    CNode tail = null;

    void insertEnd(int data) {
        CNode newNode = new CNode();
        newNode.data = data;
        newNode.next = null;

        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head; // Point to itself
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head; // Make it circular
        }
    }

    void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        CNode temp = head;
        do {
            System.out.println(temp.data);
            temp = temp.next;
        } while (temp != head);
    }
}

public class CircularLL {
    public static void main(String[] args) {
        CircularSLL cll = new CircularSLL();
        cll.insertEnd(10);
        cll.insertEnd(20);
        cll.insertEnd(30);
        cll.display();  // Output: 10, 20, 30
    }
}
