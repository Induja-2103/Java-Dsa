package Stack;
public class StackDriver {

	public static void main(String[] args) {

		StackLL st=new StackLL();

		st.push(10);

		st.push(20);

		st.push(30);

		st.push(40);

		int val=st.pop();

		System.out.println((val==Integer.MIN_VALUE)? "Stack UnderFlow":val);

		val=st.pop();

		System.out.println((val==Integer.MIN_VALUE)? "Stack UnderFlow":val);

		val=st.pop();

		System.out.println((val==Integer.MIN_VALUE)? "Stack UnderFlow":val);

		val=st.pop();

		System.out.println((val==Integer.MIN_VALUE)? "Stack UnderFlow":val);

		val=st.peek();

		System.out.println((val==Integer.MIN_VALUE)? "Stack UnderFlow":val);

	}




}




class Node {

	int data;

	Node next;

	Node(int data){

		this.data=data;

		next=null;

	}

}




class StackLL {

	Node top=null;




	void push(int data) {

		Node newNode=new Node(data);

		newNode.next=top;

		top=newNode;

	}




	int pop() {

		if(top==null){

			return Integer.MIN_VALUE;

		}

		int temp=top.data;

		top=top.next;

		return temp;

	}




	int peek() {

		if(top==null){

			return Integer.MIN_VALUE;

		}

		return top.data;

	}




	int size() {

		if(top==null) {

			return 0;

		}

		int count=0;

		Node current=top;

		while(current!=null) {

			count++;

			current=current.next;

		}

		return count;

	}

}


