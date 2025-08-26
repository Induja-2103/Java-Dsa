package  LinkedList;

public class SllDriver {
    public static void main(String[] args) {
        SinglyLL sll=new SinglyLL();
        
        sll.display();
        sll.inBegin(5);
        sll.inBegin(25);
        sll.display();
        sll.inLast(9);
        sll.display();
        sll.atPosition(2);
        sll.display();
        sll.delete(5);
        sll.display();
        sll.sort();
        sll.display();
        sll.size();
    }
}

