package Basics;
public class Repeat{
	public static void main(String []args) {
		int num=589922;
		int arr[]=new int[10];
		int ind=0;
		while(num!=0) {
			int rem=num%10;
			arr[rem]++;
			num=num/10;
		}
		int max=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(max<arr[i]) {
				max=arr[i];
				ind=i;
			}
		}
		System.out.println(ind);
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==max) {
				System.out.println(i);
			}
				}
	}
	
}