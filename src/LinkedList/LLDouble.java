package LinkedList;

class DNode {
    int data;
    DNode next;
    DNode prev;
}

class DoubleList {
    DNode head;
    DNode tail;

    void insertBegin(int data) {
        DNode newNode = new DNode();
        newNode.data = data;

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

   
    
    void insertEnd(int data) {
        DNode newNode = new DNode();
        newNode.data = data;

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void insertPos(int data, int pos) {
        if (pos == 0) {
            insertBegin(data);
            return;
        }

        DNode cur = head;
        int count = 1;

        while (cur != null) {
            if (count == pos) {
                DNode newNode = new DNode();
                newNode.data = data;

                newNode.next = cur.next;
                if (cur.next != null) {
                    cur.next.prev = newNode;
                } else {
                    tail = newNode; // update tail if at end
                }

                cur.next = newNode;
                newNode.prev = cur;
                return;
            }
            count++;
            cur = cur.next;
        }

        System.out.println("Index out of Bounds");
    }

    void display() {
        DNode temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}

public class LLDouble extends DoubleList {
    public static void main(String[] args) {
        LLDouble dl = new LLDouble();
        dl.insertBegin(1);
        dl.insertEnd(2);
        dl.insertPos(3, 1);  // Insert 3 at position 1 (after 1)
        dl.display();        // Output: 1, 3, 2
    }
}
