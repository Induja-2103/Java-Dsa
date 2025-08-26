package Basics;
public class Digit{
	public static void main(String []args) {
		int num=5890;
		int small=9;
		while(num!=0) {
			int rem=num%10;
			if(rem<small) {
				small=rem;
			}
			num=num/10;
		}
		System.out.println(small);
	}
	
}