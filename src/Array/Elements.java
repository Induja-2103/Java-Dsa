package Array;

import java.util.Arrays;

public class Elements{
	void Distinct(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			 if(!(arr[i]==arr[i+1])) {
				 System.out.println(arr[i]);
			 }
		 }
		 System.out.println(arr[arr.length-1]);
	}
	void Duplicate(int arr[]) {
		int count=0;
		for(int i=0;i<arr.length-1;i++) {
			
			if(arr[i]==arr[i+1]) {
				count++;
				if(count==1) {
					System.out.println(arr[i]);
					}
				else {
					count=0;
				}
			}
			
		}
	}
	void Unique(int arr[]) {
		if(!(arr[0]==arr[1])){
			System.out.println(arr[0]);
		}
		for(int i=1;i<arr.length-1;i++) {
			if((arr[i]!=arr[i-1] && arr[i]!=arr[i+1])) {
				System.out.println(arr[i]);
			}
		}
		if(!(arr[arr.length-1]==arr[arr.length-2])) {
			System.out.println(arr[arr.length-1]);
		}
	}
	 public static void main(String[]args) {
		 Elements el=new Elements();
		 int arr[]= {5,7,11,6,7,8,7,6};
		 Arrays.sort(arr);
		 System.out.print("Distinct");
		 el.Distinct(arr); 
		 System.out.print("Duplicate");
		 el.Duplicate(arr);
		 System.out.print("Unique");
		 el.Unique(arr);
	 }
 }