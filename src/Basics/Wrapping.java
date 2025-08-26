package Basics;
 
public class Wrapping{
	public static void main(String[]args) {
		//autoboxing
		int num=121;
		Integer n=num;
		String st=Integer.toString(n);
		
		//unboxing
		Integer ret=Integer.parseInt(st);
		int res=ret.intValue();
		System.out.println(res);
	}
}