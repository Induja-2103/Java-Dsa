package Basics;
 
public class Recursion {

	void forward(int n) {

		if(n==1) {

			System.out.println(n);

			return;

		}

		System.out.println(n);

		forward(n-1);

	}

	public static void main(String[] args) {

		Recursion dk=new Recursion();

		dk.forward(10);

	}

}

