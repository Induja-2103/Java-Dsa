package Basics;

public class Factors{
	void factor(int n,int i) {
		if(n%i==0) {
			System.out.println(i);
		}
		if(n!=i) {
			factor(n,i+1);
		}
	}
	public static void main(String[]args) {
		Factors f=new Factors();
		f.factor(25,2);
	}
}