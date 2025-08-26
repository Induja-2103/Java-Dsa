package Stack;

public class StackDrive{
	 public static void main(String[]args) {
		 StackArray st=new StackArray();
		 st.push("Induja");
		 st.push("Boomika");
		 st.push("Elakiya");
		 st.push("Hari");
		 st.push("Akalya");
		 System.out.println((st.peek()==null)?"UnderFlow":st.peek());
		 String res=st.pop();
		 System.out.println((res==null)?"UnderFlow":res);
		 res=st.pop();
		 System.out.println((res==null)?"UnderFlow":res);
	 }
}