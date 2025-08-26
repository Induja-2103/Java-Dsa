package Basics;
 public class factor{
	 public static void main(String[]args) {
		 int num=100;
		 int count=1;
		 for(int i=1;i<=num/2;i++) {
			 if(num%i==0) {
				 System.out.println(i);
				 count++;
			 }
		 }
		 System.out.println(num);
		 System.out.println(count);
	 }
 }