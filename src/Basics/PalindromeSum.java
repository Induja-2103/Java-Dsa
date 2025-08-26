package Basics;
public class PalindromeSum{
	public static void main(String []args) {
		int num=589;
		int sum=1;
		while(num!=0) {
			int rem=num%10;
			sum*=rem;
			num=num/10;
		}
		System.out.println(sum);
	}
	
}